package com.acme.finance.revrec.contract.assignment;

import com.acme.finance.revrec.performanceobligation.template.PerformanceObligationAgreement;
import com.acme.finance.revrec.performanceobligation.template.PerformanceObligationQuotaPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedContractAssignmentFromAgreementBridge {
    private WeightedContractAssignmentFromAgreementBridge() {}

    public static Map<String, Double> summarizePerformanceObligationAgreementsForAssignment(List<PerformanceObligationAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PerformanceObligationAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedContractAssignment> deriveWeightedContractAssignmentsFromAgreement(List<PerformanceObligationAgreement> items) {
        List<WeightedContractAssignment> out = new ArrayList<>();
        for (PerformanceObligationAgreement item : items) {
            WeightedContractAssignment derived = WeightedContractAssignments.newWeightedContractAssignment(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeWeightedContractAssignment(WeightedContractAssignment item) {
        return PerformanceObligationQuotaPolicies.performanceObligationQuotaBucket(item.effectiveTotal());
    }
}
