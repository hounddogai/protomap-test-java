package com.acme.finance.spendctl.purchasecard.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardCyclePolicies {
    private PurchaseCardCyclePolicies() {}

    /** Counts how many amounts fit in a budget of 38557.0, in order. */
    public static int purchaseCardCycleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38557.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a purchase card cycle code in its canonical PCC- form. */
    public static String normalizePurchaseCardCycleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("PCC-")) {
            return clean;
        }
        return String.format("PCC-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergePurchaseCardCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
