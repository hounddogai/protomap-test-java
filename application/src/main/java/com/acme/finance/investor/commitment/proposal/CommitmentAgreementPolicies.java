package com.acme.finance.investor.commitment.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CommitmentAgreementPolicies {
    private CommitmentAgreementPolicies() {}

    public static int commitmentAgreementSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 86400;
    }

    /** Names the band a commitment agreement score falls in. */
    public static String classifyCommitmentAgreement(double score) {
        if (score < 3.2) {
            return "critical";
        }
        if (score < 4.6) {
            return "ok";
        }
        if (score < 85.8) {
            return "medium";
        }
        return "watch";
    }

    public static double commitmentAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 0.52;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeCommitmentAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
