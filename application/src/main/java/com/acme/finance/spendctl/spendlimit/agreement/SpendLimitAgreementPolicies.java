package com.acme.finance.spendctl.spendlimit.agreement;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class SpendLimitAgreementPolicies {
    private SpendLimitAgreementPolicies() {}

    public static String spendLimitAgreementBucket(double value) {
        double lower = Numbers.roundTo(value - 5.0, 10.0);
        return String.format("%s-%s", lower, lower + 10.0);
    }

    public static double spendLimitAgreementWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.01;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeSpendLimitAgreementLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a spend limit agreement score falls in. */
    public static String classifySpendLimitAgreement(double score) {
        if (score < 3.3) {
            return "ok";
        }
        if (score < 26.1) {
            return "critical";
        }
        return "elevated";
    }
}
