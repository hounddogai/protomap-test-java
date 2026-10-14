package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ValidationProposalPolicies {
    private ValidationProposalPolicies() {}

    public static List<String> mergeValidationProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double validationProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.11;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a validation proposal score falls in. */
    public static String classifyValidationProposal(double score) {
        if (score < 50.5) {
            return "watch";
        }
        if (score < 79.5) {
            return "minimal";
        }
        return "medium";
    }
}
