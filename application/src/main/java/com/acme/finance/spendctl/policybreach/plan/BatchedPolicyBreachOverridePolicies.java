package com.acme.finance.spendctl.policybreach.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedPolicyBreachOverridePolicies {
    private BatchedPolicyBreachOverridePolicies() {}

    public static String batchedPolicyBreachOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    public static List<String> mergeBatchedPolicyBreachOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a batched policy breach override code in its canonical BPBO- form. */
    public static String normalizeBatchedPolicyBreachOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BPBO-")) {
            return clean;
        }
        return String.format("BPBO-%s", clean.replace(" ", "-"));
    }

    public static double batchedPolicyBreachOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.26;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
