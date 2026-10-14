package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.taxops.taxreturn.policy.SeasonalTaxReturnTemplatePolicies;
import com.acme.finance.taxops.taxreturn.policy.TaxReturnRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BatchedFilingEstimateFromRequestBridge {
    private BatchedFilingEstimateFromRequestBridge() {}

    public static Map<String, Double> summarizeTaxReturnRequestsForEstimate(List<TaxReturnRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<BatchedFilingEstimate> deriveBatchedFilingEstimatesFromRequest(List<TaxReturnRequest> items) {
        List<BatchedFilingEstimate> out = new ArrayList<>();
        for (TaxReturnRequest item : items) {
            BatchedFilingEstimate derived = BatchedFilingEstimates.newBatchedFilingEstimate(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleBatchedFilingEstimate(BatchedFilingEstimate item) {
        return SeasonalTaxReturnTemplatePolicies.normalizeSeasonalTaxReturnTemplateCode(item.getCode());
    }
}
