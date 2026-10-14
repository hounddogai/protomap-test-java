package com.acme.finance.cashmgmt.sweep.sweepnotice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedSweepTemplatePolicies {
    private CappedSweepTemplatePolicies() {}

    public static List<String> mergeCappedSweepTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Puts a capped sweep template code in its canonical CST- form. */
    public static String normalizeCappedSweepTemplateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("CST-")) {
            return clean;
        }
        return String.format("CST-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 49101.0, in order. */
    public static int cappedSweepTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49101.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int cappedSweepTemplateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
