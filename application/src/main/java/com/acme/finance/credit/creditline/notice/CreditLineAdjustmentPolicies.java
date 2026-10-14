package com.acme.finance.credit.creditline.notice;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class CreditLineAdjustmentPolicies {
    private CreditLineAdjustmentPolicies() {}

    /** Names the band a credit line adjustment score falls in. */
    public static String classifyCreditLineAdjustment(double score) {
        if (score < 33.0) {
            return "elevated";
        }
        if (score < 51.0) {
            return "low";
        }
        if (score < 71.2) {
            return "watch";
        }
        if (score < 79.1) {
            return "medium";
        }
        return "ok";
    }

    public static List<String> mergeCreditLineAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
