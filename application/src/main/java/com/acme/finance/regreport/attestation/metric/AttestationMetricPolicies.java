package com.acme.finance.regreport.attestation.metric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AttestationMetricPolicies {
    private AttestationMetricPolicies() {}

    /** Puts a attestation metric code in its canonical AM- form. */
    public static String normalizeAttestationMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AM-")) {
            return clean;
        }
        return String.format("AM-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationMetric() {
        Policy policy = Retries.defaultPolicy("attestation-metric");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
