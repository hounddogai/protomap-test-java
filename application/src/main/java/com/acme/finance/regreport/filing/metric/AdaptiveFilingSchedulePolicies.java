package com.acme.finance.regreport.filing.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveFilingSchedulePolicies {
    private AdaptiveFilingSchedulePolicies() {}

    public static List<String> mergeAdaptiveFilingScheduleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 64601.0, in order. */
    public static int adaptiveFilingScheduleBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 64601.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a adaptive filing schedule code in its canonical AFS- form. */
    public static String normalizeAdaptiveFilingScheduleCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("AFS-")) {
            return clean;
        }
        return String.format("AFS-%s", clean.replace(" ", "-"));
    }
}
