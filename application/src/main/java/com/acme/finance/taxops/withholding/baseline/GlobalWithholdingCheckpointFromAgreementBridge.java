package com.acme.finance.taxops.withholding.baseline;

import com.acme.finance.taxops.taxreturn.assignment.LegacyTaxReturnReviewPolicies;
import com.acme.finance.taxops.taxreturn.assignment.TaxReturnAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class GlobalWithholdingCheckpointFromAgreementBridge {
    private GlobalWithholdingCheckpointFromAgreementBridge() {}

    public static Map<String, Double> summarizeTaxReturnAgreementsForCheckpoint(List<TaxReturnAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TaxReturnAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<GlobalWithholdingCheckpoint> deriveGlobalWithholdingCheckpointsFromAgreement(List<TaxReturnAgreement> items) {
        List<GlobalWithholdingCheckpoint> out = new ArrayList<>();
        for (TaxReturnAgreement item : items) {
            GlobalWithholdingCheckpoint derived = GlobalWithholdingCheckpoints.newGlobalWithholdingCheckpoint(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleGlobalWithholdingCheckpoint(GlobalWithholdingCheckpoint item) {
        return LegacyTaxReturnReviewPolicies.classifyLegacyTaxReturnReview(item.weightedExposure());
    }
}
