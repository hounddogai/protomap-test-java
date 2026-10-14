package com.acme.finance.leasing.rightofuse.plan;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PrimaryRightOfUseOverridePolicies {
    private PrimaryRightOfUseOverridePolicies() {}

    /** Names the band a primary right of use override score falls in. */
    public static String classifyPrimaryRightOfUseOverride(double score) {
        if (score < 7.7) {
            return "watch";
        }
        if (score < 63.2) {
            return "low";
        }
        if (score < 68.7) {
            return "minimal";
        }
        return "ok";
    }

    public static List<String> mergePrimaryRightOfUseOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double primaryRightOfUseOverrideWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.52;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
