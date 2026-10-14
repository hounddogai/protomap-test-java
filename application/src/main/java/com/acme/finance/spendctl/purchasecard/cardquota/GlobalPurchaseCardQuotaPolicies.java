package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class GlobalPurchaseCardQuotaPolicies {
    private GlobalPurchaseCardQuotaPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeGlobalPurchaseCardQuota() {
        Policy policy = Retries.defaultPolicy("global-purchase-card-quota");
        int calls = 0;
        int used;
        try {
            used = policy.run(attempt -> attempt >= 3);
        } catch (RuntimeException failure) {
            return -1;
        }
        calls += used;
        return calls;
    }

    /** Names the band a global purchase card quota score falls in. */
    public static String classifyGlobalPurchaseCardQuota(double score) {
        if (score < 35.2) {
            return "minimal";
        }
        if (score < 55.4) {
            return "low";
        }
        return "medium";
    }

    public static List<String> mergeGlobalPurchaseCardQuotaLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
