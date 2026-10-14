package com.acme.finance.spendctl.policybreach.breachforecast;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PolicyBreachTierPolicies {
    private PolicyBreachTierPolicies() {}

    /** Puts a policy breach tier code in its canonical PBT- form. */
    public static String normalizePolicyBreachTierCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PBT-")) {
            return clean;
        }
        return String.format("PBT-%s", clean.replace(" ", "-"));
    }

    /** Names the band a policy breach tier score falls in. */
    public static String classifyPolicyBreachTier(double score) {
        if (score < 4.2) {
            return "elevated";
        }
        if (score < 76.0) {
            return "low";
        }
        if (score < 94.4) {
            return "high";
        }
        return "ok";
    }

    public static List<String> mergePolicyBreachTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String policyBreachTierBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }
}
