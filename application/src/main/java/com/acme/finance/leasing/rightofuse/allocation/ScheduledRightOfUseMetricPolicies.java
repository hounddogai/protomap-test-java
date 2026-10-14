package com.acme.finance.leasing.rightofuse.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledRightOfUseMetricPolicies {
    private ScheduledRightOfUseMetricPolicies() {}

    public static List<String> mergeScheduledRightOfUseMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 71261.0, in order. */
    public static int scheduledRightOfUseMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 71261.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a scheduled right of use metric code in its canonical SROUM- form. */
    public static String normalizeScheduledRightOfUseMetricCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SROUM-")) {
            return clean;
        }
        return String.format("SROUM-%s", clean.replace(" ", "-"));
    }

    public static String scheduledRightOfUseMetricBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
