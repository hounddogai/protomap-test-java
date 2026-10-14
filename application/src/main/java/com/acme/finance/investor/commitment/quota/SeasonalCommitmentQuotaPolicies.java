package com.acme.finance.investor.commitment.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SeasonalCommitmentQuotaPolicies {
    private SeasonalCommitmentQuotaPolicies() {}

    public static List<String> mergeSeasonalCommitmentQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a seasonal commitment quota score falls in. */
    public static String classifySeasonalCommitmentQuota(double score) {
        if (score < 23.2) {
            return "critical";
        }
        if (score < 29.4) {
            return "low";
        }
        if (score < 47.3) {
            return "minimal";
        }
        return "watch";
    }

    public static int seasonalCommitmentQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 60;
    }
}
