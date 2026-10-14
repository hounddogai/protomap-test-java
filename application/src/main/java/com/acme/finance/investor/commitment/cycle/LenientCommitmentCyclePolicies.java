package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientCommitmentCyclePolicies {
    private LenientCommitmentCyclePolicies() {}

    public static int lenientCommitmentCycleSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        // No grace period.
        return span / 86400;
    }

    /** Names the band a lenient commitment cycle score falls in. */
    public static String classifyLenientCommitmentCycle(double score) {
        if (score < 9.8) {
            return "medium";
        }
        if (score < 26.6) {
            return "elevated";
        }
        if (score < 27.4) {
            return "minimal";
        }
        return "watch";
    }

    public static List<String> mergeLenientCommitmentCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
