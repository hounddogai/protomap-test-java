package com.acme.finance.fpna.planversion.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredPlanVersionRulePolicies {
    private TieredPlanVersionRulePolicies() {}

    /** Puts a tiered plan version rule code in its canonical TPVR- form. */
    public static String normalizeTieredPlanVersionRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TPVR-")) {
            return clean;
        }
        return String.format("TPVR-%s", clean.replace(" ", "-"));
    }

    public static String tieredPlanVersionRuleBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeTieredPlanVersionRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 82686.0, in order. */
    public static int tieredPlanVersionRuleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 82686.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
