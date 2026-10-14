package com.acme.finance.investor.allocation.proposal;

import com.acme.finance.investor.fund.preference.FallbackFundPreferencePolicies;
import com.acme.finance.investor.fund.preference.ManualFundMapping;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AllocationPreferenceFromMappingBridge {
    private AllocationPreferenceFromMappingBridge() {}

    public static Map<String, Double> summarizeManualFundMappingsForPreference(List<ManualFundMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ManualFundMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<AllocationPreference> deriveAllocationPreferencesFromMapping(List<ManualFundMapping> items) {
        List<AllocationPreference> out = new ArrayList<>();
        for (ManualFundMapping item : items) {
            AllocationPreference derived = AllocationPreferences.newAllocationPreference(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String scoreAllocationPreference(AllocationPreference item) {
        return FallbackFundPreferencePolicies.fallbackFundPreferenceBucket(item.measuredValue());
    }
}
