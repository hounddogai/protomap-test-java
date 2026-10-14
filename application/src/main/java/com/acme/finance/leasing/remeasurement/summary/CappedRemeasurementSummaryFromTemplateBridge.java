package com.acme.finance.leasing.remeasurement.summary;

import com.acme.finance.leasing.remeasurement.proposal.RemeasurementProposalPolicies;
import com.acme.finance.leasing.remeasurement.proposal.RemeasurementTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CappedRemeasurementSummaryFromTemplateBridge {
    private CappedRemeasurementSummaryFromTemplateBridge() {}

    public static Map<String, Double> summarizeRemeasurementTemplatesForSummary(List<RemeasurementTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedValue(), Double::sum);
        }
        return totals;
    }

    public static List<CappedRemeasurementSummary> deriveCappedRemeasurementSummariesFromTemplate(List<RemeasurementTemplate> items) {
        List<CappedRemeasurementSummary> out = new ArrayList<>();
        for (RemeasurementTemplate item : items) {
            CappedRemeasurementSummary derived = CappedRemeasurementSummaries.newCappedRemeasurementSummary(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balanceCappedRemeasurementSummary(CappedRemeasurementSummary item) {
        return RemeasurementProposalPolicies.normalizeRemeasurementProposalCode(item.getCode());
    }
}
