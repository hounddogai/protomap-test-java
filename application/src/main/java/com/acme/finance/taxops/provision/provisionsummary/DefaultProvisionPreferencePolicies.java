package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DefaultProvisionPreferencePolicies {
    private DefaultProvisionPreferencePolicies() {}

    public static String defaultProvisionPreferenceBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }

    /** Names the band a default provision preference score falls in. */
    public static String classifyDefaultProvisionPreference(double score) {
        if (score < 55.7) {
            return "critical";
        }
        if (score < 80.7) {
            return "watch";
        }
        return "elevated";
    }

    /** Counts how many amounts fit in a budget of 13230.0, in order. */
    public static int defaultProvisionPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 13230.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static List<String> mergeDefaultProvisionPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
