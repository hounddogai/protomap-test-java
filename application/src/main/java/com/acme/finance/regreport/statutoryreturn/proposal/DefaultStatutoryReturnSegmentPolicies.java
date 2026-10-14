package com.acme.finance.regreport.statutoryreturn.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultStatutoryReturnSegmentPolicies {
    private DefaultStatutoryReturnSegmentPolicies() {}

    /** Counts how many amounts fit in a budget of 67965.0, in order. */
    public static int defaultStatutoryReturnSegmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 67965.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeDefaultStatutoryReturnSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
