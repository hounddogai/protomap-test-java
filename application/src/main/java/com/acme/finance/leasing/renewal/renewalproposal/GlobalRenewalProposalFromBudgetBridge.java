package com.acme.finance.leasing.renewal.renewalproposal;

import com.acme.finance.leasing.amortization.amortizationsummary.AmortizationBatchPolicies;
import com.acme.finance.leasing.amortization.amortizationsummary.SeasonalAmortizationBudget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalRenewalProposalFromBudgetBridge {
    private GlobalRenewalProposalFromBudgetBridge() {}

    public static Map<String, Double> summarizeSeasonalAmortizationBudgetsForProposal(List<SeasonalAmortizationBudget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SeasonalAmortizationBudget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalRenewalProposal> deriveGlobalRenewalProposalsFromBudget(List<SeasonalAmortizationBudget> items) {
        List<GlobalRenewalProposal> out = new ArrayList<>();
        for (SeasonalAmortizationBudget item : items) {
            GlobalRenewalProposal derived = GlobalRenewalProposals.newGlobalRenewalProposal(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double estimateGlobalRenewalProposal(GlobalRenewalProposal item) {
        return AmortizationBatchPolicies.amortizationBatchWeight(4, true);
    }
}
