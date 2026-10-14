package com.acme.finance.fpna.planversion.threshold;

import com.acme.finance.fpna.variance.bundle.VarianceCycle;
import com.acme.finance.fpna.variance.bundle.VarianceCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PlanVersionNoticeFromCycleBridge {
    private PlanVersionNoticeFromCycleBridge() {}

    public static Map<String, Double> summarizeVarianceCyclesForNotice(List<VarianceCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (VarianceCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PlanVersionNotice> derivePlanVersionNoticesFromCycle(List<VarianceCycle> items) {
        List<PlanVersionNotice> out = new ArrayList<>();
        for (VarianceCycle item : items) {
            PlanVersionNotice derived = PlanVersionNotices.newPlanVersionNotice(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchPlanVersionNotice(PlanVersionNotice item) {
        return VarianceCyclePolicies.normalizeVarianceCycleCode(item.getCode());
    }
}
