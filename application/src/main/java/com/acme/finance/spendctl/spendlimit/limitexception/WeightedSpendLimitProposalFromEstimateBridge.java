package com.acme.finance.spendctl.spendlimit.limitexception;

import com.acme.finance.spendctl.receipt.receiptagreement.ReceiptEstimate;
import com.acme.finance.spendctl.receipt.receiptagreement.ReceiptRecordPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WeightedSpendLimitProposalFromEstimateBridge {
    private WeightedSpendLimitProposalFromEstimateBridge() {}

    public static Map<String, Double> summarizeReceiptEstimatesForProposal(List<ReceiptEstimate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ReceiptEstimate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveValue(), Double::sum);
        }
        return totals;
    }

    public static List<WeightedSpendLimitProposal> deriveWeightedSpendLimitProposalsFromEstimate(List<ReceiptEstimate> items) {
        List<WeightedSpendLimitProposal> out = new ArrayList<>();
        for (ReceiptEstimate item : items) {
            WeightedSpendLimitProposal derived = WeightedSpendLimitProposals.newWeightedSpendLimitProposal(
                    item.getCode() + "-plan",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String rankWeightedSpendLimitProposal(WeightedSpendLimitProposal item) {
        return ReceiptRecordPolicies.receiptRecordBucket(item.projectedValue());
    }
}
