package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class VarianceLedgerPolicies {
    private VarianceLedgerPolicies() {}

    public static List<String> mergeVarianceLedgerLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a variance ledger code in its canonical VL- form. */
    public static String normalizeVarianceLedgerCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("VL-")) {
            return clean;
        }
        return String.format("VL-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 3370.0, in order. */
    public static int varianceLedgerBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3370.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double varianceLedgerWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.09;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
