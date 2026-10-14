package com.acme.finance.taxops.taxreturn.window;

import com.acme.finance.taxops.withholding.slot.FallbackWithholdingException;
import com.acme.finance.taxops.withholding.slot.WithholdingEstimatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class TaxReturnReviewFromExceptionBridge {
    private TaxReturnReviewFromExceptionBridge() {}

    public static Map<String, Double> summarizeFallbackWithholdingExceptionsForReview(List<FallbackWithholdingException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FallbackWithholdingException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<TaxReturnReview> deriveTaxReturnReviewsFromException(List<FallbackWithholdingException> items) {
        List<TaxReturnReview> out = new ArrayList<>();
        for (FallbackWithholdingException item : items) {
            TaxReturnReview derived = TaxReturnReviews.newTaxReturnReview(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planTaxReturnReview(TaxReturnReview item) {
        return WithholdingEstimatePolicies.classifyWithholdingEstimate(item.effectiveLoad());
    }
}
