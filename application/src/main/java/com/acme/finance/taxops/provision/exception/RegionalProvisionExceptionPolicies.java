package com.acme.finance.taxops.provision.exception;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class RegionalProvisionExceptionPolicies {
    private RegionalProvisionExceptionPolicies() {}

    /** Names the band a regional provision exception score falls in. */
    public static String classifyRegionalProvisionException(double score) {
        if (score < 43.9) {
            return "minimal";
        }
        if (score < 64.2) {
            return "low";
        }
        return "high";
    }

    public static List<String> mergeRegionalProvisionExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String regionalProvisionExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Counts how many amounts fit in a budget of 4080.0, in order. */
    public static int regionalProvisionExceptionBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 4080.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
