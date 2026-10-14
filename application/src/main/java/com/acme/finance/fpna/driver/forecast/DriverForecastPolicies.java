package com.acme.finance.fpna.driver.forecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverForecastPolicies {
    private DriverForecastPolicies() {}

    public static List<String> mergeDriverForecastLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 48640.0, in order. */
    public static int driverForecastBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 48640.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int driverForecastSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a driver forecast code in its canonical DF- form. */
    public static String normalizeDriverForecastCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DF-")) {
            return clean;
        }
        return String.format("DF-%s", clean.replace(" ", "-"));
    }
}
