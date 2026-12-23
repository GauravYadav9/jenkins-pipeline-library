import com.cloudbees.groovy.cps.NonCPS

@NonCPS
def call(Object value) {
    if (value == null) {
        return ''
    }
    return value.toString()
        .replace('&', '&amp;')
        .replace('<', '&lt;')
        .replace('>', '&gt;')
        .replace('"', '&quot;')
        .replace("'", '&#39;')
}
