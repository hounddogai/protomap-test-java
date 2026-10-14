package com.acme.finance.taxops.withholding.schedule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RollingWithholdingSchedulePolicies {
    private RollingWithholdingSchedulePolicies() {}

    public static String rollingWithholdingScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    public static List<String> mergeRollingWithholdingScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 67350.0, in order. */
    public static int rollingWithholdingScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67350.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a rolling withholding schedule score falls in. */
    public static String classifyRollingWithholdingSchedule(double score) {
        if (score < 34.3) {
            return "medium";
        }
        if (score < 49.6) {
            return "minimal";
        }
        if (score < 51.2) {
            return "ok";
        }
        return "high";
    }
}
