package com.acme.finance.cashmgmt.cashposition.positionquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredCashPositionManifestPolicies {
    private TieredCashPositionManifestPolicies() {}

    /** Names the band a tiered cash position manifest score falls in. */
    public static String classifyTieredCashPositionManifest(double score) {
        if (score < 72.7) {
            return "critical";
        }
        if (score < 74.8) {
            return "elevated";
        }
        if (score < 77.3) {
            return "medium";
        }
        if (score < 87.6) {
            return "minimal";
        }
        return "low";
    }

    public static List<String> mergeTieredCashPositionManifestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String tieredCashPositionManifestBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
