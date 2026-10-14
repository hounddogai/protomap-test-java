package com.acme.finance.taxops.taxreturn.summary;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class TaxReturnBaselinePolicies {
    private TaxReturnBaselinePolicies() {}

    /** Names the band a tax return baseline score falls in. */
    public static String classifyTaxReturnBaseline(double score) {
        if (score < 55.6) {
            return "medium";
        }
        if (score < 83.1) {
            return "minimal";
        }
        return "ok";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeTaxReturnBaseline() {
        Policy policy = Retries.defaultPolicy("tax-return-baseline");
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

    /** Puts a tax return baseline code in its canonical TRB- form. */
    public static String normalizeTaxReturnBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRB-")) {
            return clean;
        }
        return String.format("TRB-%s", clean.replace(" ", "-"));
    }

    public static String taxReturnBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
