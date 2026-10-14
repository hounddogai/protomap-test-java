package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.regreport.filing.quota.FilingGroupPolicies;
import com.acme.finance.regreport.filing.quota.FilingQuota;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StatutoryReturnAuditFromQuotaBridge {
    private StatutoryReturnAuditFromQuotaBridge() {}

    public static Map<String, Double> summarizeFilingQuotasForAudit(List<FilingQuota> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FilingQuota item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StatutoryReturnAudit> deriveStatutoryReturnAuditsFromQuota(List<FilingQuota> items) {
        List<StatutoryReturnAudit> out = new ArrayList<>();
        for (FilingQuota item : items) {
            StatutoryReturnAudit derived = StatutoryReturnAudits.newStatutoryReturnAudit(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String rankStatutoryReturnAudit(StatutoryReturnAudit item) {
        return FilingGroupPolicies.filingGroupBucket(item.projectedVolume());
    }
}
