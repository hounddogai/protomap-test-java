package com.acme.finance.regreport.attestation.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ScheduledAttestationBaselinePolicies {
    private ScheduledAttestationBaselinePolicies() {}

    public static List<String> mergeScheduledAttestationBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a scheduled attestation baseline score falls in. */
    public static String classifyScheduledAttestationBaseline(double score) {
        if (score < 28.8) {
            return "high";
        }
        if (score < 60.7) {
            return "critical";
        }
        if (score < 90.0) {
            return "low";
        }
        return "watch";
    }

    /** Counts how many amounts fit in a budget of 61056.0, in order. */
    public static int scheduledAttestationBaselineBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 61056.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static String scheduledAttestationBaselineBucket(double value) {
        double lower = Numbers.roundTo(value - 50.0, 100.0);
        return String.format("%s-%s", lower, lower + 100.0);
    }
}
