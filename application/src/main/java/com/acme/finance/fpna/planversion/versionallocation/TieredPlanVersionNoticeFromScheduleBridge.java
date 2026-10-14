package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.fpna.allocation.bundle.WeightedAllocationSchedule;
import com.acme.finance.fpna.allocation.bundle.WeightedAllocationSchedulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TieredPlanVersionNoticeFromScheduleBridge {
    private TieredPlanVersionNoticeFromScheduleBridge() {}

    public static Map<String, Double> summarizeWeightedAllocationSchedulesForNotice(List<WeightedAllocationSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (WeightedAllocationSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<TieredPlanVersionNotice> deriveTieredPlanVersionNoticesFromSchedule(List<WeightedAllocationSchedule> items) {
        List<TieredPlanVersionNotice> out = new ArrayList<>();
        for (WeightedAllocationSchedule item : items) {
            TieredPlanVersionNotice derived = TieredPlanVersionNotices.newTieredPlanVersionNotice(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeTieredPlanVersionNotice(TieredPlanVersionNotice item) {
        return WeightedAllocationSchedulePolicies.weightedAllocationScheduleBucket(item.projectedValue());
    }
}
