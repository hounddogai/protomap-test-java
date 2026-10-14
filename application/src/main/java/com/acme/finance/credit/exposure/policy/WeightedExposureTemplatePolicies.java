package com.acme.finance.credit.exposure.policy;

import com.acme.finance.kit.numbers.Numbers;
import java.util.List;

public final class WeightedExposureTemplatePolicies {
    private WeightedExposureTemplatePolicies() {}

    public static double weightedExposureTemplateWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 10) * 0.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Counts how many amounts fit in a budget of 24407.0, in order. */
    public static int weightedExposureTemplateBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 24407.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    /** Names the band a weighted exposure template score falls in. */
    public static String classifyWeightedExposureTemplate(double score) {
        if (score < 21.7) {
            return "ok";
        }
        if (score < 35.9) {
            return "watch";
        }
        if (score < 46.5) {
            return "medium";
        }
        if (score < 57.7) {
            return "minimal";
        }
        return "critical";
    }
}
