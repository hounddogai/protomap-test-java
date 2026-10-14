package com.acme.finance.leasing.amortization.snapshot;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AmortizationProposalPolicies {
    private AmortizationProposalPolicies() {}

    public static List<String> mergeAmortizationProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a amortization proposal score falls in. */
    public static String classifyAmortizationProposal(double score) {
        if (score < 34.4) {
            return "ok";
        }
        if (score < 80.1) {
            return "minimal";
        }
        if (score < 88.8) {
            return "medium";
        }
        return "high";
    }
}
