package com.acme.finance.leasing.paymentschedule.score;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.numbers.Numbers;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleEntryPolicies {
    private PaymentScheduleEntryPolicies() {}

    public static String paymentScheduleEntryBucket(double value) {
        double lower = Numbers.roundTo(value - 25.0, 50.0);
        return String.format("%s-%s", lower, lower + 50.0);
    }

    /** Names the band a payment schedule entry score falls in. */
    public static String classifyPaymentScheduleEntry(double score) {
        if (score < 19.0) {
            return "low";
        }
        if (score < 22.6) {
            return "medium";
        }
        if (score < 59.3) {
            return "high";
        }
        return "elevated";
    }

    public static List<String> mergePaymentScheduleEntryLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
