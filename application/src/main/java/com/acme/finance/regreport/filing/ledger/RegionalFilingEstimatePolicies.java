package com.acme.finance.regreport.filing.ledger;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalFilingEstimatePolicies {
    private RegionalFilingEstimatePolicies() {}

    /** Counts how many amounts fit in a budget of 73211.0, in order. */
    public static int regionalFilingEstimateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 73211.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static double regionalFilingEstimateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.71;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a regional filing estimate score falls in. */
    public static String classifyRegionalFilingEstimate(double score) {
        if (score < 78.1) {
            return "elevated";
        }
        if (score < 98.4) {
            return "medium";
        }
        return "ok";
    }

    public static List<String> mergeRegionalFilingEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
