package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class PendingAccrualQuotaPolicies {
    private PendingAccrualQuotaPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probePendingAccrualQuota() {
        Policy policy = Retries.defaultPolicy("pending-accrual-quota");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 2);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    public static List<String> mergePendingAccrualQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }

    /** Names the band a pending accrual quota score falls in. */
    public static String classifyPendingAccrualQuota(double score) {
        if (score < 36.8) {
            return "elevated";
        }
        if (score < 79.6) {
            return "critical";
        }
        return "low";
    }
}
