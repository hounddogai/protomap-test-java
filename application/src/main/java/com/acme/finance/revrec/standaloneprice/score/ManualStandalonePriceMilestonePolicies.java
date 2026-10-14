package com.acme.finance.revrec.standaloneprice.score;

public final class ManualStandalonePriceMilestonePolicies {
    private ManualStandalonePriceMilestonePolicies() {}

    public static int manualStandalonePriceMilestoneSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 300) {
            return 0;
        }
        return span / 3600;
    }

    /** Names the band a manual standalone price milestone score falls in. */
    public static String classifyManualStandalonePriceMilestone(double score) {
        if (score < 36.5) {
            return "minimal";
        }
        if (score < 61.9) {
            return "critical";
        }
        if (score < 73.9) {
            return "watch";
        }
        return "medium";
    }
}
