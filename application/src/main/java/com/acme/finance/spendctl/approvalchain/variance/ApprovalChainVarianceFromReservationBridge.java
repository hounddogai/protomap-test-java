package com.acme.finance.spendctl.approvalchain.variance;

import com.acme.finance.spendctl.spendlimit.request.SpendLimitBundlePolicies;
import com.acme.finance.spendctl.spendlimit.request.SpendLimitReservation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ApprovalChainVarianceFromReservationBridge {
    private ApprovalChainVarianceFromReservationBridge() {}

    public static Map<String, Double> summarizeSpendLimitReservationsForVariance(List<SpendLimitReservation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (SpendLimitReservation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveExposure(), Double::sum);
        }
        return totals;
    }

    public static List<ApprovalChainVariance> deriveApprovalChainVariancesFromReservation(List<SpendLimitReservation> items) {
        List<ApprovalChainVariance> out = new ArrayList<>();
        for (SpendLimitReservation item : items) {
            ApprovalChainVariance derived = ApprovalChainVariances.newApprovalChainVariance(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreApprovalChainVariance(ApprovalChainVariance item) {
        return SpendLimitBundlePolicies.classifySpendLimitBundle(item.weightedValue());
    }
}
