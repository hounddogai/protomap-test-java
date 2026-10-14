package com.acme.finance.taxops.withholding.withholdingbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class WithholdingProfilePolicies {
    private WithholdingProfilePolicies() {}

    public static String withholdingProfileBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }

    /** Names the band a withholding profile score falls in. */
    public static String classifyWithholdingProfile(double score) {
        if (score < 35.9) {
            return "watch";
        }
        if (score < 89.6) {
            return "elevated";
        }
        return "critical";
    }

    /** Counts how many amounts fit in a budget of 38895.0, in order. */
    public static int withholdingProfileBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 38895.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeWithholdingProfileLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
