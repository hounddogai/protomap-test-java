package com.acme.finance.leasing.paymentschedule.checkpoint;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleOverridePolicies {
    private PaymentScheduleOverridePolicies() {}

    public static List<String> mergePaymentScheduleOverrideLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    public static String paymentScheduleOverrideBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a payment schedule override score falls in. */
    public static String classifyPaymentScheduleOverride(double score) {
        if (score < 24.2) {
            return "low";
        }
        if (score < 61.9) {
            return "watch";
        }
        if (score < 91.7) {
            return "critical";
        }
        return "medium";
    }
}
