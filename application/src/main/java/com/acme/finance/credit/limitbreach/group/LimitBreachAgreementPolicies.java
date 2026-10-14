package com.acme.finance.credit.limitbreach.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class LimitBreachAgreementPolicies {
    private LimitBreachAgreementPolicies() {}

    public static List<String> mergeLimitBreachAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double limitBreachAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 5) * 2.12;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a limit breach agreement score falls in. */
    public static String classifyLimitBreachAgreement(double score) {
        if (score < 25.5) {
            return "watch";
        }
        if (score < 50.2) {
            return "elevated";
        }
        return "high";
    }
}
