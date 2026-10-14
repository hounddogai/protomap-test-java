package com.acme.finance.investor.fund.summary;

import com.acme.finance.investor.allocation.estimate.AllocationEstimate;
import com.acme.finance.investor.allocation.estimate.AllocationForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class FundProposalFromEstimateBridge {
    private FundProposalFromEstimateBridge() {}

    public static Map<String, Double> summarizeAllocationEstimatesForProposal(List<AllocationEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AllocationEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netExposure(), Double::sum);
        }
        return totals;
    }

    public static List<FundProposal> deriveFundProposalsFromEstimate(List<AllocationEstimate> items) {
        List<FundProposal> out = new ArrayList<>();
        for (AllocationEstimate item : items) {
            FundProposal derived = FundProposals.newFundProposal(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleFundProposal(FundProposal item) {
        return AllocationForecastPolicies.classifyAllocationForecast(item.projectedExposure());
    }
}
