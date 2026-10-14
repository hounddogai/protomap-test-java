package com.acme.finance.regreport.filing.audit;

import com.acme.finance.regreport.statutoryreturn.threshold.CappedStatutoryReturnVariancePolicies;
import com.acme.finance.regreport.statutoryreturn.threshold.StatutoryReturnRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FilingAuditFromRequestBridge {
    private FilingAuditFromRequestBridge() {}

    public static Map<String, Double> summarizeStatutoryReturnRequestsForAudit(List<StatutoryReturnRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StatutoryReturnRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<FilingAudit> deriveFilingAuditsFromRequest(List<StatutoryReturnRequest> items) {
        List<FilingAudit> out = new ArrayList<>();
        for (StatutoryReturnRequest item : items) {
            FilingAudit derived = FilingAudits.newFilingAudit(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double resolveFilingAudit(FilingAudit item) {
        return CappedStatutoryReturnVariancePolicies.cappedStatutoryReturnVarianceWeight(3, true);
    }
}
