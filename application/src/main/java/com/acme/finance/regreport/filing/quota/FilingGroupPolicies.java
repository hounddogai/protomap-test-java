package com.acme.finance.regreport.filing.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FilingGroupPolicies {
    private FilingGroupPolicies() {}

    /** Counts how many amounts fit in a budget of 87305.0, in order. */
    public static int filingGroupBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 87305.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String filingGroupBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static List<String> mergeFilingGroupLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a filing group score falls in. */
    public static String classifyFilingGroup(double score) {
        if (score < 62.3) {
            return "high";
        }
        if (score < 87.0) {
            return "watch";
        }
        return "critical";
    }
}
