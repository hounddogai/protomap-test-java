package com.acme.finance.leasing.renewal.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class WeightedRenewalOverridePolicies {
    private WeightedRenewalOverridePolicies() {}

    /** Counts how many amounts fit in a budget of 14966.0, in order. */
    public static int weightedRenewalOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 14966.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a weighted renewal override code in its canonical WRO- form. */
    public static String normalizeWeightedRenewalOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("WRO-")) {
            return clean;
        }
        return String.format("WRO-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeWeightedRenewalOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
