package com.acme.finance.credit.collateral.collateralbundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LegacyCollateralRequestPolicies {
    private LegacyCollateralRequestPolicies() {}

    /** Names the band a legacy collateral request score falls in. */
    public static String classifyLegacyCollateralRequest(double score) {
        if (score < 18.7) {
            return "critical";
        }
        if (score < 30.2) {
            return "medium";
        }
        if (score < 65.8) {
            return "high";
        }
        if (score < 76.3) {
            return "ok";
        }
        return "minimal";
    }

    public static List<String> mergeLegacyCollateralRequestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
