package com.acme.finance.taxops.withholding.estimate;

import com.acme.finance.taxops.taxlot.review.PendingTaxLotReview;
import com.acme.finance.taxops.taxlot.review.TaxLotTemplatePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class WithholdingAuditFromReviewBridge {
    private WithholdingAuditFromReviewBridge() {}

    public static Map<String, Double> summarizePendingTaxLotReviewsForAudit(List<PendingTaxLotReview> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingTaxLotReview item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<WithholdingAudit> deriveWithholdingAuditsFromReview(List<PendingTaxLotReview> items) {
        List<WithholdingAudit> out = new ArrayList<>();
        for (PendingTaxLotReview item : items) {
            WithholdingAudit derived = WithholdingAudits.newWithholdingAudit(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String applyWithholdingAudit(WithholdingAudit item) {
        return TaxLotTemplatePolicies.classifyTaxLotTemplate(item.projectedVolume());
    }
}
