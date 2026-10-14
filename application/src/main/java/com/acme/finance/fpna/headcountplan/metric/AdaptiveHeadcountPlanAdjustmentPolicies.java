package com.acme.finance.fpna.headcountplan.metric;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.retry.Policy;
import com.acme.finance.kit.retry.Retries;
import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public final class AdaptiveHeadcountPlanAdjustmentPolicies {
    private AdaptiveHeadcountPlanAdjustmentPolicies() {}

    /** Runs the default retry policy against a probe that succeeds late. */
    public static int probeAdaptiveHeadcountPlanAdjustment() {
        Policy policy = Retries.defaultPolicy("adaptive-headcount-plan-adjustment");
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

    public static List<String> mergeAdaptiveHeadcountPlanAdjustmentLabels(List<String> left, List<String> right) {
        List<String> merged = new ArrayList<>(left);
        for (String tag : right) {
            merged.add(Text.normalize(tag));
        }
        return Lists.uniqueStrings(merged);
    }
}
