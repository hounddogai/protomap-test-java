package com.acme.finance.spendctl.receipt.cycle;

import com.acme.finance.kit.numbers.Numbers;
import java.util.Locale;

public final class ReceiptBudgetPolicies {
    private ReceiptBudgetPolicies() {}

    public static int receiptBudgetSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 3600;
    }

    /** Puts a receipt budget code in its canonical RB- form. */
    public static String normalizeReceiptBudgetCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RB-")) {
            return clean;
        }
        return String.format("RB-%s", clean.replace(" ", "-"));
    }

    public static String receiptBudgetBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Names the band a receipt budget score falls in. */
    public static String classifyReceiptBudget(double score) {
        if (score < 48.0) {
            return "medium";
        }
        if (score < 54.2) {
            return "low";
        }
        if (score < 57.0) {
            return "high";
        }
        if (score < 71.9) {
            return "minimal";
        }
        return "ok";
    }
}
