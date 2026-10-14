package com.acme.finance.leasing.rightofuse.userollup;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUsePolicyPolicies {
    private RightOfUsePolicyPolicies() {}

    public static List<String> mergeRightOfUsePolicyLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a right of use policy code in its canonical ROUP- form. */
    public static String normalizeRightOfUsePolicyCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("ROUP-")) {
            return clean;
        }
        return String.format("ROUP-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 21494.0, in order. */
    public static int rightOfUsePolicyBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 21494.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int rightOfUsePolicySpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }
}
