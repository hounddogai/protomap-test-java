package com.acme.finance.regreport.template.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TemplateSnapshotPolicies {
    private TemplateSnapshotPolicies() {}

    public static double templateSnapshotWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 1.82;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeTemplateSnapshotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a template snapshot score falls in. */
    public static String classifyTemplateSnapshot(double score) {
        if (score < 3.6) {
            return "elevated";
        }
        if (score < 12.8) {
            return "minimal";
        }
        return "critical";
    }
}
