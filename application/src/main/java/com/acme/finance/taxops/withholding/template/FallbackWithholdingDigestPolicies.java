package com.acme.finance.taxops.withholding.template;

import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.List;
import java.util.Locale;

public final class FallbackWithholdingDigestPolicies {
    private FallbackWithholdingDigestPolicies() {}

    /** Counts how many amounts fit in a budget of 30540.0, in order. */
    public static int fallbackWithholdingDigestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 30540.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a fallback withholding digest code in its canonical FWD- form. */
    public static String normalizeFallbackWithholdingDigestCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FWD-")) {
            return clean;
        }
        return String.format("FWD-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeFallbackWithholdingDigest() {
        Policy policy = Retries.defaultPolicy("fallback-withholding-digest");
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
