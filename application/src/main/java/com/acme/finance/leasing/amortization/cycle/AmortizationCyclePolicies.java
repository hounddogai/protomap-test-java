package com.acme.finance.leasing.amortization.cycle;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AmortizationCyclePolicies {
    private AmortizationCyclePolicies() {}

    public static double amortizationCycleWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.28;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeAmortizationCycleLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a amortization cycle score falls in. */
    public static String classifyAmortizationCycle(double score) {
        if (score < 51.1) {
            return "watch";
        }
        if (score < 90.8) {
            return "ok";
        }
        if (score < 95.4) {
            return "minimal";
        }
        return "critical";
    }
}
