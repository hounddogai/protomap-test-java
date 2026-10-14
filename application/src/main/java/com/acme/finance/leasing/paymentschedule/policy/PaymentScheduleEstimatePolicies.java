package com.acme.finance.leasing.paymentschedule.policy;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PaymentScheduleEstimatePolicies {
    private PaymentScheduleEstimatePolicies() {}

    public static List<String> mergePaymentScheduleEstimateLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a payment schedule estimate score falls in. */
    public static String classifyPaymentScheduleEstimate(double score) {
        if (score < 4.8) {
            return "minimal";
        }
        if (score < 97.8) {
            return "watch";
        }
        return "high";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePaymentScheduleEstimate() {
        Policy policy = Retries.defaultPolicy("payment-schedule-estimate");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 4);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
