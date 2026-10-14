package com.acme.finance.revrec.schedule.schedulenotice;

import com.acme.finance.revrec.contract.contractbundle.BatchedContractBundlePolicies;
import com.acme.finance.revrec.contract.contractbundle.BatchedContractProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduleEntryFromProfileBridge {
    private ScheduleEntryFromProfileBridge() {}

    public static Map<String, Double> summarizeBatchedContractProfilesForEntry(List<BatchedContractProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedContractProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduleEntry> deriveScheduleEntriesFromProfile(List<BatchedContractProfile> items) {
        List<ScheduleEntry> out = new ArrayList<>();
        for (BatchedContractProfile item : items) {
            ScheduleEntry derived = ScheduleEntries.newScheduleEntry(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String computeScheduleEntry(ScheduleEntry item) {
        return BatchedContractBundlePolicies.normalizeBatchedContractBundleCode(item.getCode());
    }
}
