package com.acme.finance.taxops.taxreturn.recorditem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxReturnSegmentPolicies {
    private TaxReturnSegmentPolicies() {}

    public static int taxReturnSegmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 3600) {
            return 0;
        }
        return span / 86400;
    }

    /** Puts a tax return segment code in its canonical TRS- form. */
    public static String normalizeTaxReturnSegmentCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TRS-")) {
            return clean;
        }
        return String.format("TRS-%s", clean.replace(" ", "-"));
    }

    public static List<String> mergeTaxReturnSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 10909.0, in order. */
    public static int taxReturnSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 10909.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
