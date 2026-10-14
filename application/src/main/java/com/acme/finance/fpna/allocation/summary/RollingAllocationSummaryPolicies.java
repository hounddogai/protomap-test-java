package com.acme.finance.fpna.allocation.summary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RollingAllocationSummaryPolicies {
    private RollingAllocationSummaryPolicies() {}

    /** Puts a rolling allocation summary code in its canonical RAS- form. */
    public static String normalizeRollingAllocationSummaryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("RAS-")) {
            return clean;
        }
        return String.format("RAS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeRollingAllocationSummaryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 70202.0, in order. */
    public static int rollingAllocationSummaryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 70202.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a rolling allocation summary score falls in. */
    public static String classifyRollingAllocationSummary(double score) {
        if (score < 20.3) {
            return "critical";
        }
        if (score < 23.3) {
            return "elevated";
        }
        return "watch";
    }
}
