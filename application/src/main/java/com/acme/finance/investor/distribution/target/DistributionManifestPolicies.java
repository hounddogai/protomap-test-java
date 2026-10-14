package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DistributionManifestPolicies {
    private DistributionManifestPolicies() {}

    public static List<String> mergeDistributionManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 49289.0, in order. */
    public static int distributionManifestBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 49289.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
