package com.acme.finance.closeops.reconciliation.reconciliationcycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictReconciliationWindowPolicies {
    private StrictReconciliationWindowPolicies() {}

    /** Counts how many amounts fit in a budget of 59879.0, in order. */
    public static int strictReconciliationWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 59879.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a strict reconciliation window code in its canonical SRW- form. */
    public static String normalizeStrictReconciliationWindowCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SRW-")) {
            return clean;
        }
        return String.format("SRW-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeStrictReconciliationWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
