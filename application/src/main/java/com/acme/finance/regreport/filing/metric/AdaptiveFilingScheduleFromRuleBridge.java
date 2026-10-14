package com.acme.finance.regreport.filing.metric;

import com.acme.finance.regreport.attestation.ledger.DefaultAttestationRule;
import com.acme.finance.regreport.attestation.ledger.LegacyAttestationPreferencePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveFilingScheduleFromRuleBridge {
    private AdaptiveFilingScheduleFromRuleBridge() {}

    public static Map<String, Double> summarizeDefaultAttestationRulesForSchedule(List<DefaultAttestationRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultAttestationRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveFilingSchedule> deriveAdaptiveFilingSchedulesFromRule(List<DefaultAttestationRule> items) {
        List<AdaptiveFilingSchedule> out = new ArrayList<>();
        for (DefaultAttestationRule item : items) {
            AdaptiveFilingSchedule derived = AdaptiveFilingSchedules.newAdaptiveFilingSchedule(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double planAdaptiveFilingSchedule(AdaptiveFilingSchedule item) {
        return LegacyAttestationPreferencePolicies.legacyAttestationPreferenceWeight(9, true);
    }
}
