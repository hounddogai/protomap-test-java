package com.acme.finance.revrec.deferral.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CappedDeferralMilestonePolicies {
    private CappedDeferralMilestonePolicies() {}

    /** Names the band a capped deferral milestone score falls in. */
    public static String classifyCappedDeferralMilestone(double score) {
        if (score < 13.4) {
            return "elevated";
        }
        if (score < 84.5) {
            return "minimal";
        }
        if (score < 85.1) {
            return "watch";
        }
        return "ok";
    }

    public static List<String> mergeCappedDeferralMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
