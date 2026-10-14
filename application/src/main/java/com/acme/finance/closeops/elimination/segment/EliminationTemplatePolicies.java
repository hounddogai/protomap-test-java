package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class EliminationTemplatePolicies {
    private EliminationTemplatePolicies() {}

    public static List<String> mergeEliminationTemplateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a elimination template score falls in. */
    public static String classifyEliminationTemplate(double score) {
        if (score < 42.8) {
            return "medium";
        }
        if (score < 50.3) {
            return "elevated";
        }
        if (score < 70.4) {
            return "high";
        }
        return "watch";
    }

    public static double eliminationTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 0.68;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }
}
