package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.fpna.headcountplan.recorditem.HeadcountPlanSlot;
import com.acme.finance.fpna.headcountplan.recorditem.HeadcountPlanSnapshotPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DriverVarianceFromSlotBridge {
    private DriverVarianceFromSlotBridge() {}

    public static Map<String, Double> summarizeHeadcountPlanSlotsForVariance(List<HeadcountPlanSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (HeadcountPlanSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netValue(), Double::sum);
        }
        return totals;
    }

    public static List<DriverVariance> deriveDriverVariancesFromSlot(List<HeadcountPlanSlot> items) {
        List<DriverVariance> out = new ArrayList<>();
        for (HeadcountPlanSlot item : items) {
            DriverVariance derived = DriverVariances.newDriverVariance(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String resolveDriverVariance(DriverVariance item) {
        return HeadcountPlanSnapshotPolicies.headcountPlanSnapshotBucket(item.measuredValue());
    }
}
