package com.acme.finance.taxops.nexus.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalNexusSlotPolicies {
    private SeasonalNexusSlotPolicies() {}

    public static List<String> mergeSeasonalNexusSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a seasonal nexus slot score falls in. */
    public static String classifySeasonalNexusSlot(double score) {
        if (score < 5.0) {
            return "low";
        }
        if (score < 67.1) {
            return "elevated";
        }
        if (score < 87.9) {
            return "minimal";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 42067.0, in order. */
    public static int seasonalNexusSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 42067.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int seasonalNexusSlotSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
