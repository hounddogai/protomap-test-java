package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DriverSchedulePolicies {
    private DriverSchedulePolicies() {}

    /** Counts how many amounts fit in a budget of 5530.0, in order. */
    public static int driverScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 5530.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeDriverScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a driver schedule score falls in. */
    public static String classifyDriverSchedule(double score) {
        if (score < 21.3) {
            return "elevated";
        }
        if (score < 43.4) {
            return "watch";
        }
        if (score < 91.4) {
            return "high";
        }
        if (score < 93.5) {
            return "ok";
        }
        return "low";
    }

    /** Puts a driver schedule code in its canonical DS- form. */
    public static String normalizeDriverScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("DS-")) {
            return clean;
        }
        return String.format("DS-%s", clean.replace(" ", "-"));
    }
}
