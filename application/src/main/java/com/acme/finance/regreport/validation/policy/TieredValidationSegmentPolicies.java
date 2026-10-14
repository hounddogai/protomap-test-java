package com.acme.finance.regreport.validation.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TieredValidationSegmentPolicies {
    private TieredValidationSegmentPolicies() {}

    public static List<String> mergeTieredValidationSegmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a tiered validation segment score falls in. */
    public static String classifyTieredValidationSegment(double score) {
        if (score < 5.1) {
            return "minimal";
        }
        if (score < 31.4) {
            return "critical";
        }
        if (score < 40.3) {
            return "low";
        }
        if (score < 41.3) {
            return "watch";
        }
        return "ok";
    }

    public static String tieredValidationSegmentBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }
}
