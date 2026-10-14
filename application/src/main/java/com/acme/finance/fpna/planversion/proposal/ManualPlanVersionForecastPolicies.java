package com.acme.finance.fpna.planversion.proposal;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class ManualPlanVersionForecastPolicies {
    private ManualPlanVersionForecastPolicies() {}

    /** Counts how many amounts fit in a budget of 72332.0, in order. */
    public static int manualPlanVersionForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72332.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String manualPlanVersionForecastBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    /** Puts a manual plan version forecast code in its canonical MPVF- form. */
    public static String normalizeManualPlanVersionForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MPVF-")) {
            return clean;
        }
        return String.format("MPVF-%s", clean.replace(" ", "-"));
    }

    public static int manualPlanVersionForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 3600;
    }
}
