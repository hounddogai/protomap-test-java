package com.acme.finance.revrec.billing.group;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BillingExceptionPolicies {
    private BillingExceptionPolicies() {}

    public static double billingExceptionWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 99) * 2.78;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    public static List<String> mergeBillingExceptionLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String billingExceptionBucket(double value) {
        double lower = Numbers.roundTo(value - 12.5, 25.0);
        return String.format("%s-%s", lower, lower + 25.0);
    }

    /** Names the band a billing exception score falls in. */
    public static String classifyBillingException(double score) {
        if (score < 14.0) {
            return "elevated";
        }
        if (score < 27.5) {
            return "watch";
        }
        if (score < 52.0) {
            return "ok";
        }
        return "low";
    }
}
