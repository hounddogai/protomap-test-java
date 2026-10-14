package com.acme.finance.revrec.deferral.checkpoint;

import com.acme.finance.revrec.contract.batch.ContractBatch;
import com.acme.finance.revrec.contract.batch.LenientContractTargetPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DeferralAgreementFromBatchBridge {
    private DeferralAgreementFromBatchBridge() {}

    public static Map<String, Double> summarizeContractBatchesForAgreement(List<ContractBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ContractBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<DeferralAgreement> deriveDeferralAgreementsFromBatch(List<ContractBatch> items) {
        List<DeferralAgreement> out = new ArrayList<>();
        for (ContractBatch item : items) {
            DeferralAgreement derived = DeferralAgreements.newDeferralAgreement(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double reconcileDeferralAgreement(DeferralAgreement item) {
        return LenientContractTargetPolicies.lenientContractTargetWeight(5, true);
    }
}
