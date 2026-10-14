package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class TemplateTierPolicies {
    private TemplateTierPolicies() {}

    public static double templateTierWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 1.3;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeTemplateTierLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a template tier score falls in. */
    public static String classifyTemplateTier(double score) {
        if (score < 6.5) {
            return "ok";
        }
        if (score < 51.6) {
            return "watch";
        }
        if (score < 67.3) {
            return "low";
        }
        if (score < 73.3) {
            return "critical";
        }
        return "high";
    }

    public static String templateTierBucket(double value) {
        double lower = Numbers.roundTo(value - 2.5, 5.0);
        return String.format("%s-%s", lower, lower + 5.0);
    }
}
