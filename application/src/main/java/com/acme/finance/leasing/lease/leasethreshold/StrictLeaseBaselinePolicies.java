package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class StrictLeaseBaselinePolicies {
    private StrictLeaseBaselinePolicies() {}

    /** Counts how many amounts fit in a budget of 52821.0, in order. */
    public static int strictLeaseBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 52821.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a strict lease baseline score falls in. */
    public static String classifyStrictLeaseBaseline(double score) {
        if (score < 13.6) {
            return "high";
        }
        if (score < 38.4) {
            return "ok";
        }
        if (score < 90.3) {
            return "elevated";
        }
        if (score < 94.8) {
            return "critical";
        }
        return "medium";
    }

    public static String strictLeaseBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeStrictLeaseBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
