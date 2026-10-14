package com.acme.finance.leasing.paymentschedule.baseline;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleBaselinePolicies {
    private PaymentScheduleBaselinePolicies() {}

    public static List<String> mergePaymentScheduleBaselineLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static double paymentScheduleBaselineWeight(int priority, boolean active) {
        double weight = (double) Numbers.clamp(priority, 0, 9) * 2.44;
        if (!active) {
            weight = weight / 2.0;
        }
        return Math.round(weight * 100.0) / 100.0;
    }

    /** Names the band a payment schedule baseline score falls in. */
    public static String classifyPaymentScheduleBaseline(double score) {
        if (score < 2.2) {
            return "critical";
        }
        if (score < 34.3) {
            return "ok";
        }
        if (score < 71.7) {
            return "watch";
        }
        if (score < 82.4) {
            return "elevated";
        }
        return "minimal";
    }
}
