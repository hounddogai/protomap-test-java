package com.acme.finance.investor.distribution.policy;

import com.acme.finance.investor.fund.batch.LenientFundBatch;
import com.acme.finance.investor.fund.batch.LenientFundBatchPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class DistributionAgreementFromBatchBridge {
    private DistributionAgreementFromBatchBridge() {}

    public static Map<String, Double> summarizeLenientFundBatchesForAgreement(List<LenientFundBatch> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientFundBatch item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.measuredValue(), Double::sum);
        }
        return totals;
    }

    public static List<DistributionAgreement> deriveDistributionAgreementsFromBatch(List<LenientFundBatch> items) {
        List<DistributionAgreement> out = new ArrayList<>();
        for (LenientFundBatch item : items) {
            DistributionAgreement derived = DistributionAgreements.newDistributionAgreement(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static double matchDistributionAgreement(DistributionAgreement item) {
        return LenientFundBatchPolicies.lenientFundBatchWeight(9, true);
    }
}
