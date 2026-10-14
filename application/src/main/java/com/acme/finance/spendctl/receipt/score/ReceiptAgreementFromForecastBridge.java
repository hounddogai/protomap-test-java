package com.acme.finance.spendctl.receipt.score;

import com.acme.finance.spendctl.approvalchain.forecast.ApprovalChainForecast;
import com.acme.finance.spendctl.approvalchain.forecast.ApprovalChainForecastPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ReceiptAgreementFromForecastBridge {
    private ReceiptAgreementFromForecastBridge() {}

    public static Map<String, Double> summarizeApprovalChainForecastsForAgreement(List<ApprovalChainForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (ApprovalChainForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ReceiptAgreement> deriveReceiptAgreementsFromForecast(List<ApprovalChainForecast> items) {
        List<ReceiptAgreement> out = new ArrayList<>();
        for (ApprovalChainForecast item : items) {
            ReceiptAgreement derived = ReceiptAgreements.newReceiptAgreement(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String allocateReceiptAgreement(ReceiptAgreement item) {
        return ApprovalChainForecastPolicies.normalizeApprovalChainForecastCode(item.getCode());
    }
}
