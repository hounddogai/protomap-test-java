package com.acme.finance.leasing.lease.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LeaseSchedulePolicies {
    private LeaseSchedulePolicies() {}

    /** Names the band a lease schedule score falls in. */
    public static String classifyLeaseSchedule(double score) {
        if (score < 9.3) {
            return "ok";
        }
        if (score < 13.6) {
            return "critical";
        }
        if (score < 84.2) {
            return "watch";
        }
        if (score < 85.7) {
            return "minimal";
        }
        return "low";
    }

    /** Counts how many amounts fit in a budget of 89356.0, in order. */
    public static int leaseScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 89356.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String leaseScheduleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeLeaseScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
