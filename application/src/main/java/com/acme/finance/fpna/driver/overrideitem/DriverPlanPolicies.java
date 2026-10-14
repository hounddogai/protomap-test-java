package com.acme.finance.fpna.driver.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DriverPlanPolicies {
    private DriverPlanPolicies() {}

    public static double driverPlanWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.66;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a driver plan score falls in. */
    public static String classifyDriverPlan(double score) {
        if (score < 19.3) {
            return "high";
        }
        if (score < 98.2) {
            return "critical";
        }
        return "ok";
    }

    public static List<String> mergeDriverPlanLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 74347.0, in order. */
    public static int driverPlanBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 74347.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
