package com.acme.finance.leasing.amortization.exception;

import com.acme.finance.leasing.rightofuse.plan.CappedRightOfUsePlanPolicies;
import com.acme.finance.leasing.rightofuse.plan.RollingRightOfUseSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientAmortizationSummaryFromSlotBridge {
    private LenientAmortizationSummaryFromSlotBridge() {}

    public static Map<String, Double> summarizeRollingRightOfUseSlotsForSummary(List<RollingRightOfUseSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RollingRightOfUseSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LenientAmortizationSummary> deriveLenientAmortizationSummariesFromSlot(List<RollingRightOfUseSlot> items) {
        List<LenientAmortizationSummary> out = new ArrayList<>();
        for (RollingRightOfUseSlot item : items) {
            LenientAmortizationSummary derived = LenientAmortizationSummaries.newLenientAmortizationSummary(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String splitLenientAmortizationSummary(LenientAmortizationSummary item) {
        return CappedRightOfUsePlanPolicies.cappedRightOfUsePlanBucket(item.adjustedVolume());
    }
}
