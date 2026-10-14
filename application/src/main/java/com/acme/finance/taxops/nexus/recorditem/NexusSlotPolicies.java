package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class NexusSlotPolicies {
    private NexusSlotPolicies() {}

    /** Counts how many amounts fit in a budget of 22978.0, in order. */
    public static int nexusSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 22978.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int nexusSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeNexusSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
