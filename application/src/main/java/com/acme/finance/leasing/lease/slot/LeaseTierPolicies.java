package com.acme.finance.leasing.lease.slot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LeaseTierPolicies {
    private LeaseTierPolicies() {}

    /** Counts how many amounts fit in a budget of 54730.0, in order. */
    public static int leaseTierBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 54730.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a lease tier score falls in. */
    public static String classifyLeaseTier(double score) {
        if (score < 38.9) {
            return "minimal";
        }
        if (score < 54.4) {
            return "ok";
        }
        if (score < 58.4) {
            return "critical";
        }
        if (score < 95.1) {
            return "low";
        }
        return "medium";
    }

    public static List<String> mergeLeaseTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
