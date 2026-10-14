package com.acme.finance.leasing.paymentschedule.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleMilestonePolicies {
    private PaymentScheduleMilestonePolicies() {}

    /** Names the band a payment schedule milestone score falls in. */
    public static String classifyPaymentScheduleMilestone(double score) {
        if (score < 11.9) {
            return "ok";
        }
        if (score < 64.9) {
            return "low";
        }
        return "medium";
    }

    public static List<String> mergePaymentScheduleMilestoneLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
