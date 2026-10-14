package com.acme.finance.cashmgmt.forecast.template;

import com.acme.finance.cashmgmt.bankstatement.claim.FallbackBankStatementRecord;
import com.acme.finance.cashmgmt.bankstatement.claim.ScheduledBankStatementClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ScheduledForecastGroupFromRecordBridge {
    private ScheduledForecastGroupFromRecordBridge() {}

    public static Map<String, Double> summarizeFallbackBankStatementRecordsForGroup(List<FallbackBankStatementRecord> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackBankStatementRecord item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<ScheduledForecastGroup> deriveScheduledForecastGroupsFromRecord(List<FallbackBankStatementRecord> items) {
        List<ScheduledForecastGroup> out = new ArrayList<>();
        for (FallbackBankStatementRecord item : items) {
            ScheduledForecastGroup derived = ScheduledForecastGroups.newScheduledForecastGroup(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String allocateScheduledForecastGroup(ScheduledForecastGroup item) {
        return ScheduledBankStatementClaimPolicies.normalizeScheduledBankStatementClaimCode(item.getCode());
    }
}
