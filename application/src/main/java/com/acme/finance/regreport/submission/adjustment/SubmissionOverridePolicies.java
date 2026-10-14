package com.acme.finance.regreport.submission.adjustment;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SubmissionOverridePolicies {
    private SubmissionOverridePolicies() {}

    /** Puts a submission override code in its canonical SO- form. */
    public static String normalizeSubmissionOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SO-")) {
            return clean;
        }
        return String.format("SO-%s", clean.replace(" ", "-"));
    }

    public static int submissionOverrideSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 60;
    }

    /** Counts how many amounts fit in a budget of 44289.0, in order. */
    public static int submissionOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 44289.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String submissionOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }
}
