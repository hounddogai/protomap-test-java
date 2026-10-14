package com.acme.finance.taxops.provision.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ProvisionMappingPolicies {
    private ProvisionMappingPolicies() {}

    public static int provisionMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a provision mapping score falls in. */
    public static String classifyProvisionMapping(double score) {
        if (score < 15.2) {
            return "critical";
        }
        if (score < 69.7) {
            return "low";
        }
        return "ok";
    }

    /** Counts how many amounts fit in a budget of 4633.0, in order. */
    public static int provisionMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 4633.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeProvisionMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
