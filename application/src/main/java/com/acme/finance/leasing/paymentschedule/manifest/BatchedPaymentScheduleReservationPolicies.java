package com.acme.finance.leasing.paymentschedule.manifest;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class BatchedPaymentScheduleReservationPolicies {
    private BatchedPaymentScheduleReservationPolicies() {}

    public static List<String> mergeBatchedPaymentScheduleReservationLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a batched payment schedule reservation score falls in. */
    public static String classifyBatchedPaymentScheduleReservation(double score) {
        if (score < 8.3) {
            return "low";
        }
        if (score < 55.4) {
            return "minimal";
        }
        if (score < 56.0) {
            return "ok";
        }
        return "high";
    }
}
