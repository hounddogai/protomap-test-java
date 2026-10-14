package com.acme.finance.regreport.attestation.mapping;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AttestationMappingPolicies {
    private AttestationMappingPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationMapping() {
        Policy policy = Retries.defaultPolicy("attestation-mapping");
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

    /** Puts a attestation mapping code in its canonical AM- form. */
    public static String normalizeAttestationMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AM-")) {
            return clean;
        }
        return String.format("AM-%s", clean.replace(" ", "-"));
    }
}
