package com.acme.finance.credit.limitbreach.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachQuotaPolicies {
    private LimitBreachQuotaPolicies() {}

    public static List<String> mergeLimitBreachQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a limit breach quota score falls in. */
    public static String classifyLimitBreachQuota(double score) {
        if (score < 10.9) {
            return "medium";
        }
        if (score < 43.3) {
            return "ok";
        }
        if (score < 46.6) {
            return "high";
        }
        if (score < 98.7) {
            return "watch";
        }
        return "elevated";
    }
}
