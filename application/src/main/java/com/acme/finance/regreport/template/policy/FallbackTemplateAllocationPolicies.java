package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class FallbackTemplateAllocationPolicies {
    private FallbackTemplateAllocationPolicies() {}

    /** Counts how many amounts fit in a budget of 97614.0, in order. */
    public static int fallbackTemplateAllocationBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 97614.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a fallback template allocation code in its canonical FTA- form. */
    public static String normalizeFallbackTemplateAllocationCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("FTA-")) {
            return clean;
        }
        return String.format("FTA-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeFallbackTemplateAllocationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
