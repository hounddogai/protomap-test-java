package com.acme.finance.taxops.provision.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingProvisionMetricPolicies {
    private PendingProvisionMetricPolicies() {}

    public static List<String> mergePendingProvisionMetricLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 64452.0, in order. */
    public static int pendingProvisionMetricBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64452.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double pendingProvisionMetricWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
