package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class ManualAmortizationDigestPolicies {
    private ManualAmortizationDigestPolicies() {}

    /** Puts a manual amortization digest code in its canonical MAD- form. */
    public static String normalizeManualAmortizationDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MAD-")) {
            return clean;
        }
        return String.format("MAD-%s", clean.replace(" ", "-"));
    }

    public static String manualAmortizationDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeManualAmortizationDigest() {
        Policy policy = Retries.defaultPolicy("manual-amortization-digest");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a manual amortization digest score falls in. */
    public static String classifyManualAmortizationDigest(double score) {
        if (score < 21.3) {
            return "medium";
        }
        if (score < 88.3) {
            return "elevated";
        }
        return "minimal";
    }
}
