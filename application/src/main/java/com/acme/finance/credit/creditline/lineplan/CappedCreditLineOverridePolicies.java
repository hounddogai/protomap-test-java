package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import java.util.Locale;

public final class CappedCreditLineOverridePolicies {
    private CappedCreditLineOverridePolicies() {}

    public static String cappedCreditLineOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Puts a capped credit line override code in its canonical CCLO- form. */
    public static String normalizeCappedCreditLineOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CCLO-")) {
            return clean;
        }
        return String.format("CCLO-%s", clean.replace(" ", "-"));
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeCappedCreditLineOverride() {
        Policy policy = Retries.defaultPolicy("capped-credit-line-override");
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

    public static int cappedCreditLineOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }
}
