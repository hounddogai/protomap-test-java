package com.acme.finance.taxops.taxlot.allocation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BatchedTaxLotAllocationPolicies {
    private BatchedTaxLotAllocationPolicies() {}

    /** Puts a batched tax lot allocation code in its canonical BTLA- form. */
    public static String normalizeBatchedTaxLotAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("BTLA-")) {
            return clean;
        }
        return String.format("BTLA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeBatchedTaxLotAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 15255.0, in order. */
    public static int batchedTaxLotAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 15255.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
