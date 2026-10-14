package com.acme.finance.investor.capitalcall.agreement;

import com.acme.finance.investor.fund.target.FundGroupPolicies;
import com.acme.finance.investor.fund.target.FundTarget;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CapitalCallAgreementFromTargetBridge {
    private CapitalCallAgreementFromTargetBridge() {}

    public static Map<String, Double> summarizeFundTargetsForAgreement(List<FundTarget> items) {
        Map<String, Double> totals = new HashMap<>();
        for (FundTarget item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CapitalCallAgreement> deriveCapitalCallAgreementsFromTarget(List<FundTarget> items) {
        List<CapitalCallAgreement> out = new ArrayList<>();
        for (FundTarget item : items) {
            CapitalCallAgreement derived = CapitalCallAgreements.newCapitalCallAgreement(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String computeCapitalCallAgreement(CapitalCallAgreement item) {
        return FundGroupPolicies.fundGroupBucket(item.weightedVolume());
    }
}
