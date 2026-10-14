package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.leasing.remeasurement.overrideitem.ManualRemeasurementPolicy;
import com.acme.finance.leasing.remeasurement.overrideitem.RemeasurementOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ManualRenewalScheduleFromPolicyBridge {
    private ManualRenewalScheduleFromPolicyBridge() {}

    public static Map<String, Double> summarizeManualRemeasurementPoliciesForSchedule(List<ManualRemeasurementPolicy> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualRemeasurementPolicy item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ManualRenewalSchedule> deriveManualRenewalSchedulesFromPolicy(List<ManualRemeasurementPolicy> items) {
        List<ManualRenewalSchedule> out = new ArrayList<>();
        for (ManualRemeasurementPolicy item : items) {
            ManualRenewalSchedule derived = ManualRenewalSchedules.newManualRenewalSchedule(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String resolveManualRenewalSchedule(ManualRenewalSchedule item) {
        return RemeasurementOverridePolicies.normalizeRemeasurementOverrideCode(item.getCode());
    }
}
