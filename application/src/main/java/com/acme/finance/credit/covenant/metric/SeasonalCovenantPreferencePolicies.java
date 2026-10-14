package com.acme.finance.credit.covenant.metric;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;
import java.util.Locale;

public final class SeasonalCovenantPreferencePolicies {
    private SeasonalCovenantPreferencePolicies() {}

    /** Counts how many amounts fit in a budget of 87495.0, in order. */
    public static int seasonalCovenantPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87495.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String seasonalCovenantPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a seasonal covenant preference code in its canonical SCP- form. */
    public static String normalizeSeasonalCovenantPreferenceCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SCP-")) {
            return clean;
        }
        return String.format("SCP-%s", clean.replace(" ", "-"));
    }
}
