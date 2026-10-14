package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class WithholdingDigestPolicies {
    private WithholdingDigestPolicies() {}

    /** Puts a withholding digest code in its canonical WD- form. */
    public static String normalizeWithholdingDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WD-")) {
            return clean;
        }
        return String.format("WD-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeWithholdingDigest() {
        Policy policy = Retries.defaultPolicy("withholding-digest");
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

    public static String withholdingDigestBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a withholding digest score falls in. */
    public static String classifyWithholdingDigest(double score) {
        if (score < 5.5) {
            return "ok";
        }
        if (score < 10.9) {
            return "critical";
        }
        if (score < 41.4) {
            return "low";
        }
        if (score < 93.1) {
            return "watch";
        }
        return "medium";
    }
}
