package com.acme.finance.closeops.reconciliation.adjustment;

import com.acme.finance.closeops.periodclose.summary.PeriodCloseProposal;
import com.acme.finance.closeops.periodclose.summary.PeriodCloseProposalPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReconciliationForecastFromProposalBridge {
    private ReconciliationForecastFromProposalBridge() {}

    public static Map<String, Double> summarizePeriodCloseProposalsForForecast(List<PeriodCloseProposal> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PeriodCloseProposal item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<ReconciliationForecast> deriveReconciliationForecastsFromProposal(List<PeriodCloseProposal> items) {
        List<ReconciliationForecast> out = new ArrayList<>();
        for (PeriodCloseProposal item : items) {
            ReconciliationForecast derived = ReconciliationForecasts.newReconciliationForecast(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchReconciliationForecast(ReconciliationForecast item) {
        return PeriodCloseProposalPolicies.classifyPeriodCloseProposal(item.adjustedExposure());
    }
}
