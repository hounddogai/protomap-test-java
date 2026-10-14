package com.acme.finance.regreport.template.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TemplateEntryPolicies {
    private TemplateEntryPolicies() {}

    /** Puts a template entry code in its canonical TE- form. */
    public static String normalizeTemplateEntryCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("TE-")) {
            return clean;
        }
        return String.format("TE-%s", clean.replace(" ", "-"));
    }

    /** Counts how many amounts fit in a budget of 88348.0, in order. */
    public static int templateEntryBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 88348.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeTemplateEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
