package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.leasing.remeasurement.rule.RemeasurementRule;
import com.acme.finance.leasing.remeasurement.rule.ScheduledRemeasurementOverridePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyAmortizationRecordFromRuleBridge {
    private LegacyAmortizationRecordFromRuleBridge() {}

    public static Map<String, Double> summarizeRemeasurementRulesForRecord(List<RemeasurementRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyAmortizationRecord> deriveLegacyAmortizationRecordsFromRule(List<RemeasurementRule> items) {
        List<LegacyAmortizationRecord> out = new ArrayList<>();
        for (RemeasurementRule item : items) {
            LegacyAmortizationRecord derived = LegacyAmortizationRecords.newLegacyAmortizationRecord(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String planLegacyAmortizationRecord(LegacyAmortizationRecord item) {
        return ScheduledRemeasurementOverridePolicies.classifyScheduledRemeasurementOverride(item.weightedVolume());
    }
}
