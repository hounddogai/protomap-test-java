package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredFundTierPolicies {
    private TieredFundTierPolicies() {}

    public static List<String> mergeTieredFundTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a tiered fund tier score falls in. */
    public static String classifyTieredFundTier(double score) {
        if (score < 22.7) {
            return "elevated";
        }
        if (score < 44.9) {
            return "high";
        }
        if (score < 49.6) {
            return "medium";
        }
        if (score < 94.7) {
            return "minimal";
        }
        return "low";
    }
}
