package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class EliminationProposalPolicies {
    private EliminationProposalPolicies() {}

    public static List<String> mergeEliminationProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String eliminationProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double eliminationProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 1.46;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a elimination proposal score falls in. */
    public static String classifyEliminationProposal(double score) {
        if (score < 5.9) {
            return "high";
        }
        if (score < 74.3) {
            return "ok";
        }
        if (score < 82.7) {
            return "minimal";
        }
        return "critical";
    }
}
