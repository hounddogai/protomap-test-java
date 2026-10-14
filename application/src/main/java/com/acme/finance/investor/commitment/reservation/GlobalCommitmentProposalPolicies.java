package com.acme.finance.investor.commitment.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalCommitmentProposalPolicies {
    private GlobalCommitmentProposalPolicies() {}

    public static List<String> mergeGlobalCommitmentProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double globalCommitmentProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.54;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a global commitment proposal score falls in. */
    public static String classifyGlobalCommitmentProposal(double score) {
        if (score < 86.4) {
            return "critical";
        }
        if (score < 96.9) {
            return "medium";
        }
        return "high";
    }
}
