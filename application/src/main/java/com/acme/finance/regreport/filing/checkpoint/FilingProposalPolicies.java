package com.acme.finance.regreport.filing.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class FilingProposalPolicies {
    private FilingProposalPolicies() {}

    public static int filingProposalSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 900) {
            return 0;
        }
        return span / 3600;
    }

    public static List<String> mergeFilingProposalLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double filingProposalWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.59;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a filing proposal score falls in. */
    public static String classifyFilingProposal(double score) {
        if (score < 36.4) {
            return "elevated";
        }
        if (score < 88.3) {
            return "critical";
        }
        return "high";
    }
}
