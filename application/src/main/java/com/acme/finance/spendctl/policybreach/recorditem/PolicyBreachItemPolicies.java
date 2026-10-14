package com.acme.finance.spendctl.policybreach.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachItemPolicies {
    private PolicyBreachItemPolicies() {}

    public static List<String> mergePolicyBreachItemLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a policy breach item code in its canonical PBI- form. */
    public static String normalizePolicyBreachItemCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBI-")) {
            return clean;
        }
        return String.format("PBI-%s", clean.replace(" ", "-"));
    }

    public static double policyBreachItemWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
