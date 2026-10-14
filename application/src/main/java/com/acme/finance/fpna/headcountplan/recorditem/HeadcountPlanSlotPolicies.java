package com.acme.finance.fpna.headcountplan.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class HeadcountPlanSlotPolicies {
    private HeadcountPlanSlotPolicies() {}

    public static List<String> mergeHeadcountPlanSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 6877.0, in order. */
    public static int headcountPlanSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6877.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a headcount plan slot code in its canonical HPS- form. */
    public static String normalizeHeadcountPlanSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("HPS-")) {
            return clean;
        }
        return String.format("HPS-%s", clean.replace(" ", "-"));
    }

    /** Names the band a headcount plan slot score falls in. */
    public static String classifyHeadcountPlanSlot(double score) {
        if (score < 44.5) {
            return "high";
        }
        if (score < 80.0) {
            return "critical";
        }
        if (score < 88.6) {
            return "elevated";
        }
        return "minimal";
    }
}
