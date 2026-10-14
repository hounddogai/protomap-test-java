package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingContractScorePolicies {
    private PendingContractScorePolicies() {}

    public static List<String> mergePendingContractScoreLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double pendingContractScoreWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.5;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static String pendingContractScoreBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a pending contract score score falls in. */
    public static String classifyPendingContractScore(double score) {
        if (score < 39.9) {
            return "ok";
        }
        if (score < 42.1) {
            return "watch";
        }
        if (score < 81.4) {
            return "minimal";
        }
        if (score < 91.5) {
            return "high";
        }
        return "elevated";
    }
}
