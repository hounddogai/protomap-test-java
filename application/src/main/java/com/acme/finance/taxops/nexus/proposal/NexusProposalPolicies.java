package com.acme.finance.taxops.nexus.proposal;

import com.acme.finance.kit.numbers.Numbers;

public final class NexusProposalPolicies {
    private NexusProposalPolicies() {}

    public static String nexusProposalBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    public static double nexusProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.21;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a nexus proposal score falls in. */
    public static String classifyNexusProposal(double score) {
        if (score < 32.0) {
            return "medium";
        }
        if (score < 37.0) {
            return "high";
        }
        if (score < 73.8) {
            return "elevated";
        }
        return "minimal";
    }
}
