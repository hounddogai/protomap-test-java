package com.acme.finance.credit.creditline.audit;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class PendingCreditLineWindowPolicies {
    private PendingCreditLineWindowPolicies() {}

    /** Puts a pending credit line window code in its canonical PCLW- form. */
    public static String normalizePendingCreditLineWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCLW-")) {
            return clean;
        }
        return String.format("PCLW-%s", clean.replace(" ", "-"));
    }

    public static String pendingCreditLineWindowBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static int pendingCreditLineWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a pending credit line window score falls in. */
    public static String classifyPendingCreditLineWindow(double score) {
        if (score < 33.3) {
            return "critical";
        }
        if (score < 62.4) {
            return "ok";
        }
        if (score < 62.7) {
            return "medium";
        }
        return "low";
    }
}
