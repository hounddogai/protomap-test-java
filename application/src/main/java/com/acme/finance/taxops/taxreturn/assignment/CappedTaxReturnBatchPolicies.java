package com.acme.finance.taxops.taxreturn.assignment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedTaxReturnBatchPolicies {
    private CappedTaxReturnBatchPolicies() {}

    public static List<String> mergeCappedTaxReturnBatchLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a capped tax return batch code in its canonical CTRB- form. */
    public static String normalizeCappedTaxReturnBatchCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CTRB-")) {
            return clean;
        }
        return String.format("CTRB-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 3591.0, in order. */
    public static int cappedTaxReturnBatchBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 3591.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
