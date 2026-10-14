package com.acme.finance.credit.collateral.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CollateralOverridePolicies {
    private CollateralOverridePolicies() {}

    /** Counts how many amounts fit in a budget of 86953.0, in order. */
    public static int collateralOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 86953.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double collateralOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.55;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Puts a collateral override code in its canonical CO- form. */
    public static String normalizeCollateralOverrideCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CO-")) {
            return clean;
        }
        return String.format("CO-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeCollateralOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
