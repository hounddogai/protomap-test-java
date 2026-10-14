package com.acme.finance.spendctl.policybreach.draft;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ScheduledPolicyBreachRulePolicies {
    private ScheduledPolicyBreachRulePolicies() {}

    /** Puts a scheduled policy breach rule code in its canonical SPBR- form. */
    public static String normalizeScheduledPolicyBreachRuleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SPBR-")) {
            return clean;
        }
        return String.format("SPBR-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeScheduledPolicyBreachRuleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled policy breach rule score falls in. */
    public static String classifyScheduledPolicyBreachRule(double score) {
        if (score < 37.8) {
            return "high";
        }
        if (score < 41.0) {
            return "ok";
        }
        if (score < 57.9) {
            return "low";
        }
        if (score < 60.6) {
            return "elevated";
        }
        return "watch";
    }
}
