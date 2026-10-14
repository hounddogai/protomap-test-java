package com.acme.finance.credit.collateral.target;

import com.acme.finance.credit.creditline.slot.CreditLineTemplatePolicies;
import com.acme.finance.credit.creditline.slot.PendingCreditLineAgreement;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CollateralBatchFromAgreementBridge {
    private CollateralBatchFromAgreementBridge() {}

    public static Map<String, Double> summarizePendingCreditLineAgreementsForBatch(List<PendingCreditLineAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PendingCreditLineAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CollateralBatch> deriveCollateralBatchesFromAgreement(List<PendingCreditLineAgreement> items) {
        List<CollateralBatch> out = new ArrayList<>();
        for (PendingCreditLineAgreement item : items) {
            CollateralBatch derived = CollateralBatches.newCollateralBatch(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchCollateralBatch(CollateralBatch item) {
        return CreditLineTemplatePolicies.classifyCreditLineTemplate(item.effectiveLoad());
    }
}
