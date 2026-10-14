package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyAllocationMappingPolicies {
    private LegacyAllocationMappingPolicies() {}

    /** Counts how many amounts fit in a budget of 64097.0, in order. */
    public static int legacyAllocationMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64097.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int legacyAllocationMappingSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 60;
    }

    public static List<String> mergeLegacyAllocationMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
