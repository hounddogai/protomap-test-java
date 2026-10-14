package com.acme.finance.fpna.driver.driverrule;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class DriverDigestPolicies {
    private DriverDigestPolicies() {}

    public static List<String> mergeDriverDigestLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a driver digest score falls in. */
    public static String classifyDriverDigest(double score) {
        if (score < 55.5) {
            return "minimal";
        }
        if (score < 79.4) {
            return "watch";
        }
        if (score < 93.4) {
            return "ok";
        }
        return "elevated";
    }
}
