package com.acme.finance.regreport.filing.filingbaseline;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class RollingFilingBaselinePolicies {
    private RollingFilingBaselinePolicies() {}

    public static double rollingFilingBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.57;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a rolling filing baseline code in its canonical RFB- form. */
    public static String normalizeRollingFilingBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RFB-")) {
            return clean;
        }
        return String.format("RFB-%s", clean.replace(" ", "-"));
    }

    public static int rollingFilingBaselineSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }

    /** Counts how many amounts fit in a budget of 43136.0, in order. */
    public static int rollingFilingBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 43136.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
