package com.acme.finance.leasing.amortization.audit;

import com.acme.finance.leasing.amortization.summary.AmortizationPolicyPolicies;
import com.acme.finance.leasing.amortization.summary.BatchedAmortizationSummary;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AmortizationAuditFromSummaryBridge {
    private AmortizationAuditFromSummaryBridge() {}

    public static Map<String, Double> summarizeBatchedAmortizationSummariesForAudit(List<BatchedAmortizationSummary> items) {
        Map<String, Double> totals = new HashMap<>();
        for (BatchedAmortizationSummary item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<AmortizationAudit> deriveAmortizationAuditsFromSummary(List<BatchedAmortizationSummary> items) {
        List<AmortizationAudit> out = new ArrayList<>();
        for (BatchedAmortizationSummary item : items) {
            AmortizationAudit derived = AmortizationAudits.newAmortizationAudit(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double projectAmortizationAudit(AmortizationAudit item) {
        return AmortizationPolicyPolicies.amortizationPolicyWeight(7, true);
    }
}
