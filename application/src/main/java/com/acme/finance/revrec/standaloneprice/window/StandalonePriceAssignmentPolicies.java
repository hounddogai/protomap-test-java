package com.acme.finance.revrec.standaloneprice.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StandalonePriceAssignmentPolicies {
    private StandalonePriceAssignmentPolicies() {}

    /** Puts a standalone price assignment code in its canonical SPA- form. */
    public static String normalizeStandalonePriceAssignmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPA-")) {
            return clean;
        }
        return String.format("SPA-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 80650.0, in order. */
    public static int standalonePriceAssignmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 80650.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeStandalonePriceAssignmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static int standalonePriceAssignmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }
}
