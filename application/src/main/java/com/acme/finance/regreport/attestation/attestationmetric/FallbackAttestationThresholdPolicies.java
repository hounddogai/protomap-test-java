package com.acme.finance.regreport.attestation.attestationmetric;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class FallbackAttestationThresholdPolicies {
    private FallbackAttestationThresholdPolicies() {}

    /** Puts a fallback attestation threshold code in its canonical FAT- form. */
    public static String normalizeFallbackAttestationThresholdCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FAT-")) {
            return clean;
        }
        return String.format("FAT-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackAttestationThreshold() {
        Policy policy = Retries.defaultPolicy("fallback-attestation-threshold");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 1);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static int fallbackAttestationThresholdSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
