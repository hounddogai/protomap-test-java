package com.acme.finance.credit.rating.rule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientRatingRulePolicies {
    private LenientRatingRulePolicies() {}

    public static List<String> mergeLenientRatingRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 99420.0, in order. */
    public static int lenientRatingRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 99420.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientRatingRuleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Puts a lenient rating rule code in its canonical LRR- form. */
    public static String normalizeLenientRatingRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LRR-")) {
            return clean;
        }
        return String.format("LRR-%s", clean.replace(" ", "-"));
    }
}
