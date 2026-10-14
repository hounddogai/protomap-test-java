package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AccrualSlotPolicies {
    private AccrualSlotPolicies() {}

    public static List<String> mergeAccrualSlotLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a accrual slot score falls in. */
    public static String classifyAccrualSlot(double score) {
        if (score < 47.2) {
            return "low";
        }
        if (score < 75.3) {
            return "critical";
        }
        if (score < 84.8) {
            return "ok";
        }
        return "watch";
    }

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAccrualSlot() {
        Policy policy = Retries.defaultPolicy("accrual-slot");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 5);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }
}
