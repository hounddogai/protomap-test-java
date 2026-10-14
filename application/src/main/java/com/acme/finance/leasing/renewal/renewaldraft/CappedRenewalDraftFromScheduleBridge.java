package com.acme.finance.leasing.renewal.renewaldraft;

import com.acme.finance.leasing.lease.leaseplan.ScheduledLeaseSchedule;
import com.acme.finance.leasing.lease.leaseplan.WeightedLeaseRulePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedRenewalDraftFromScheduleBridge {
    private CappedRenewalDraftFromScheduleBridge() {}

    public static Map<String, Double> summarizeScheduledLeaseSchedulesForDraft(List<ScheduledLeaseSchedule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ScheduledLeaseSchedule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netTotal(), Double::sum);
        }
        return totals;
    }

    public static List<CappedRenewalDraft> deriveCappedRenewalDraftsFromSchedule(List<ScheduledLeaseSchedule> items) {
        List<CappedRenewalDraft> out = new ArrayList<>();
        for (ScheduledLeaseSchedule item : items) {
            CappedRenewalDraft derived = CappedRenewalDrafts.newCappedRenewalDraft(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String assignCappedRenewalDraft(CappedRenewalDraft item) {
        return WeightedLeaseRulePolicies.normalizeWeightedLeaseRuleCode(item.getCode());
    }
}
