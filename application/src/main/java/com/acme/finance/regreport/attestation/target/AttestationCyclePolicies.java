package com.acme.finance.regreport.attestation.target;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class AttestationCyclePolicies {
    private AttestationCyclePolicies() {}

    /** Puts a attestation cycle code in its canonical AC- form. */
    public static String normalizeAttestationCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AC-")) {
            return clean;
        }
        return String.format("AC-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAttestationCycle() {
        Policy policy = Retries.defaultPolicy("attestation-cycle");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
