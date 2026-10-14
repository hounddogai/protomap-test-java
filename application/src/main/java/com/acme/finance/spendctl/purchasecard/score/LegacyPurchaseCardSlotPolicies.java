package com.acme.finance.spendctl.purchasecard.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyPurchaseCardSlotPolicies {
    private LegacyPurchaseCardSlotPolicies() {}

    /** Puts a legacy purchase card slot code in its canonical LPCS- form. */
    public static String normalizeLegacyPurchaseCardSlotCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("LPCS-")) {
            return clean;
        }
        return String.format("LPCS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeLegacyPurchaseCardSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 69341.0, in order. */
    public static int legacyPurchaseCardSlotBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 69341.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double legacyPurchaseCardSlotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.91;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
