package com.acme.finance.fpna.headcountplan.preference;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class HeadcountPlanOverridePolicies {
    private HeadcountPlanOverridePolicies() {}

    /** Counts how many amounts fit in a budget of 45633.0, in order. */
    public static int headcountPlanOverrideBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 45633.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String headcountPlanOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static List<String> mergeHeadcountPlanOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
