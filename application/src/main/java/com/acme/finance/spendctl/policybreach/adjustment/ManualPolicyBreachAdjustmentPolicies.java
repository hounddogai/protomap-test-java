package com.acme.finance.spendctl.policybreach.adjustment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ManualPolicyBreachAdjustmentPolicies {
    private ManualPolicyBreachAdjustmentPolicies() {}

    public static double manualPolicyBreachAdjustmentWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.84;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static int manualPolicyBreachAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeManualPolicyBreachAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a manual policy breach adjustment code in its canonical MPBA- form. */
    public static String normalizeManualPolicyBreachAdjustmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("MPBA-")) {
            return clean;
        }
        return String.format("MPBA-%s", clean.replace(" ", "-"));
    }
}
