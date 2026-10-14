package com.acme.finance.credit.exposure.defaultexposurebundle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class ExposureCheckpointPolicies {
    private ExposureCheckpointPolicies() {}

    /** Names the band a exposure checkpoint score falls in. */
    public static String classifyExposureCheckpoint(double score) {
        if (score < 23.4) {
            return "elevated";
        }
        if (score < 41.4) {
            return "high";
        }
        return "low";
    }

    public static List<String> mergeExposureCheckpointLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
