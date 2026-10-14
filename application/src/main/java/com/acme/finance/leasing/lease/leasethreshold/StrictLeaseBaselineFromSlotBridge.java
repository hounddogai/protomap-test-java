package com.acme.finance.leasing.lease.leasethreshold;

import com.acme.finance.leasing.rightofuse.mapping.CappedRightOfUseSlot;
import com.acme.finance.leasing.rightofuse.mapping.CappedRightOfUseSlotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictLeaseBaselineFromSlotBridge {
    private StrictLeaseBaselineFromSlotBridge() {}

    public static Map<String, Double> summarizeCappedRightOfUseSlotsForBaseline(List<CappedRightOfUseSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedRightOfUseSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictLeaseBaseline> deriveStrictLeaseBaselinesFromSlot(List<CappedRightOfUseSlot> items) {
        List<StrictLeaseBaseline> out = new ArrayList<>();
        for (CappedRightOfUseSlot item : items) {
            StrictLeaseBaseline derived = StrictLeaseBaselines.newStrictLeaseBaseline(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String settleStrictLeaseBaseline(StrictLeaseBaseline item) {
        return CappedRightOfUseSlotPolicies.cappedRightOfUseSlotBucket(item.measuredValue());
    }
}
