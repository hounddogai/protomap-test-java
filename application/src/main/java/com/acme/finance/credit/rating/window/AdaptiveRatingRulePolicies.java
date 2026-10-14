package com.acme.finance.credit.rating.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveRatingRulePolicies {
    private AdaptiveRatingRulePolicies() {}

    public static int adaptiveRatingRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 60;
    }

    /** Puts a adaptive rating rule code in its canonical ARR- form. */
    public static String normalizeAdaptiveRatingRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ARR-")) {
            return clean;
        }
        return String.format("ARR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeAdaptiveRatingRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 36588.0, in order. */
    public static int adaptiveRatingRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 36588.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
