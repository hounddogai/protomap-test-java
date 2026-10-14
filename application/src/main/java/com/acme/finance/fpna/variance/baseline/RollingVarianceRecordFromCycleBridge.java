package com.acme.finance.fpna.variance.baseline;

import com.acme.finance.fpna.driver.cycle.DriverCycle;
import com.acme.finance.fpna.driver.cycle.DriverCyclePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RollingVarianceRecordFromCycleBridge {
    private RollingVarianceRecordFromCycleBridge() {}

    public static Map<String, Double> summarizeDriverCyclesForRecord(List<DriverCycle> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DriverCycle item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveTotal(), Double::sum);
        }
        return totals;
    }

    public static List<RollingVarianceRecord> deriveRollingVarianceRecordsFromCycle(List<DriverCycle> items) {
        List<RollingVarianceRecord> out = new ArrayList<>();
        for (DriverCycle item : items) {
            RollingVarianceRecord derived = RollingVarianceRecords.newRollingVarianceRecord(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateRollingVarianceRecord(RollingVarianceRecord item) {
        return DriverCyclePolicies.driverCycleBucket(item.effectiveTotal());
    }
}
