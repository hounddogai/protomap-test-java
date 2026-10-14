package com.acme.finance.closeops.periodclose.slot;

import com.acme.finance.closeops.consolidation.metric.CappedConsolidationRecordPolicies;
import com.acme.finance.closeops.consolidation.metric.ConsolidationMetric;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PeriodCloseSlotFromMetricBridge {
    private PeriodCloseSlotFromMetricBridge() {}

    public static Map<String, Double> summarizeConsolidationMetricsForSlot(List<ConsolidationMetric> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ConsolidationMetric item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<PeriodCloseSlot> derivePeriodCloseSlotsFromMetric(List<ConsolidationMetric> items) {
        List<PeriodCloseSlot> out = new ArrayList<>();
        for (ConsolidationMetric item : items) {
            PeriodCloseSlot derived = PeriodCloseSlots.newPeriodCloseSlot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double allocatePeriodCloseSlot(PeriodCloseSlot item) {
        return CappedConsolidationRecordPolicies.cappedConsolidationRecordWeight(8, true);
    }
}
