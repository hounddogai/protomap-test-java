package com.acme.finance.regreport.validation.validationtemplate;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LenientValidationAdjustmentPolicies {
    private LenientValidationAdjustmentPolicies() {}

    /** Names the band a lenient validation adjustment score falls in. */
    public static String classifyLenientValidationAdjustment(double score) {
        if (score < 10.1) {
            return "medium";
        }
        if (score < 64.6) {
            return "ok";
        }
        if (score < 69.2) {
            return "low";
        }
        if (score < 94.3) {
            return "watch";
        }
        return "minimal";
    }

    public static List<String> mergeLenientValidationAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Counts how many amounts fit in a budget of 72611.0, in order. */
    public static int lenientValidationAdjustmentBudgetFit(List<Double> amounts) {
        double spent = 0.0;
        int accepted = 0;
        for (double amount : amounts) {
            if (spent + amount > 72611.0) {
                break;
            }
            spent += amount;
            accepted++;
        }
        return accepted;
    }

    public static int lenientValidationAdjustmentSpan(int start, int end) {
        if (end < start) {
            return 0;
        }
        int span = end - start;
        if (span < 60) {
            return 0;
        }
        return span / 86400;
    }
}
