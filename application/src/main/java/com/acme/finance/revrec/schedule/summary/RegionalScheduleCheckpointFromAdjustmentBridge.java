package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.revrec.contract.bundle.ContractAdjustment;
import com.acme.finance.revrec.contract.bundle.LenientContractBundlePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RegionalScheduleCheckpointFromAdjustmentBridge {
    private RegionalScheduleCheckpointFromAdjustmentBridge() {}

    public static Map<String, Double> summarizeContractAdjustmentsForCheckpoint(List<ContractAdjustment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractAdjustment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<RegionalScheduleCheckpoint> deriveRegionalScheduleCheckpointsFromAdjustment(List<ContractAdjustment> items) {
        List<RegionalScheduleCheckpoint> out = new ArrayList<>();
        for (ContractAdjustment item : items) {
            RegionalScheduleCheckpoint derived = RegionalScheduleCheckpoints.newRegionalScheduleCheckpoint(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String matchRegionalScheduleCheckpoint(RegionalScheduleCheckpoint item) {
        return LenientContractBundlePolicies.lenientContractBundleBucket(item.netValue());
    }
}
