package com.acme.finance.spendctl.receipt.receiptscore;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ReceiptAssignmentPolicies {
    private ReceiptAssignmentPolicies() {}

    /** Counts how many amounts fit in a budget of 62804.0, in order. */
    public static int receiptAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 62804.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a receipt assignment code in its canonical RA- form. */
    public static String normalizeReceiptAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RA-")) {
            return clean;
        }
        return String.format("RA-%s", clean.replace(" ", "-"));
    }

    public static String receiptAssignmentBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a receipt assignment score falls in. */
    public static String classifyReceiptAssignment(double score) {
        if (score < 10.3) {
            return "elevated";
        }
        if (score < 86.5) {
            return "minimal";
        }
        return "ok";
    }
}
