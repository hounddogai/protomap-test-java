package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyCashPositionQuotaPolicies {
    private LegacyCashPositionQuotaPolicies() {}

    public static int legacyCashPositionQuotaSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a legacy cash position quota score falls in. */
    public static String classifyLegacyCashPositionQuota(double score) {
        if (score < 3.7) {
            return "ok";
        }
        if (score < 8.3) {
            return "watch";
        }
        if (score < 14.9) {
            return "critical";
        }
        if (score < 96.4) {
            return "medium";
        }
        return "low";
    }

    public static List<String> mergeLegacyCashPositionQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
