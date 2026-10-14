package com.acme.finance.revrec.deferral.overrideitem;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DeferralPreferencePolicies {
    private DeferralPreferencePolicies() {}

    public static List<String> mergeDeferralPreferenceLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a deferral preference score falls in. */
    public static String classifyDeferralPreference(double score) {
        if (score < 12.2) {
            return "ok";
        }
        if (score < 22.6) {
            return "critical";
        }
        if (score < 37.7) {
            return "high";
        }
        if (score < 83.6) {
            return "elevated";
        }
        return "medium";
    }

    public static int deferralPreferenceSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }

    /** Counts how many amounts fit in a budget of 24379.0, in order. */
    public static int deferralPreferenceBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24379.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }
}
