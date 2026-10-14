package com.acme.finance.regreport.filing.estimate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class SeasonalFilingEstimatePolicies {
    private SeasonalFilingEstimatePolicies() {}

    /** Counts how many amounts fit in a budget of 51136.0, in order. */
    public static int seasonalFilingEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 51136.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Puts a seasonal filing estimate code in its canonical SFE- form. */
    public static String normalizeSeasonalFilingEstimateCode(String code) {
        String clean = code.strip().toUpperCase(Locale.ROOT);
        if ("".equals(clean)) {
            return "";
        }
        if (clean.startsWith("SFE-")) {
            return clean;
        }
        return String.format("SFE-%s", clean.replace(" ", "-"));
    }

    public static int seasonalFilingEstimateSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeSeasonalFilingEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
