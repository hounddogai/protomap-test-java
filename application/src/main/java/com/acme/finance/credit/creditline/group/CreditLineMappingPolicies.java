package com.acme.finance.credit.creditline.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CreditLineMappingPolicies {
    private CreditLineMappingPolicies() {}

    /** Puts a credit line mapping code in its canonical CLM- form. */
    public static String normalizeCreditLineMappingCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CLM-")) {
            return clean;
        }
        return String.format("CLM-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 45811.0, in order. */
    public static int creditLineMappingBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45811.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeCreditLineMappingLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
