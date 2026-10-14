package com.acme.finance.credit.collateral.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TieredCollateralBaselinePolicies {
    private TieredCollateralBaselinePolicies() {}

    public static List<String> mergeTieredCollateralBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String tieredCollateralBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Puts a tiered collateral baseline code in its canonical TCB- form. */
    public static String normalizeTieredCollateralBaselineCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TCB-")) {
            return clean;
        }
        return String.format("TCB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 6914.0, in order. */
    public static int tieredCollateralBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 6914.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
