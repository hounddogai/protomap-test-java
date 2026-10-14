package com.acme.finance.spendctl.policybreach.rollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPolicyBreachRecordPolicies {
    private ManualPolicyBreachRecordPolicies() {}

    public static double manualPolicyBreachRecordWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 0.92;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeManualPolicyBreachRecordLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a manual policy breach record code in its canonical MPBR- form. */
    public static String normalizeManualPolicyBreachRecordCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MPBR-")) {
            return clean;
        }
        return String.format("MPBR-%s", clean.replace(" ", "-"));
    }
}
