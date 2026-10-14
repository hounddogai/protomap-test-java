package com.acme.finance.revrec.standaloneprice.pricewindow;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalStandalonePriceWindowPolicies {
    private SeasonalStandalonePriceWindowPolicies() {}

    public static int seasonalStandalonePriceWindowSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 86400;
    }

    public static List<String> mergeSeasonalStandalonePriceWindowLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 16577.0, in order. */
    public static int seasonalStandalonePriceWindowBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 16577.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
