package com.acme.finance.cashmgmt.pool.template;

import com.acme.finance.cashmgmt.cashposition.rule.CashPositionAuditPolicies;
import com.acme.finance.cashmgmt.cashposition.rule.CashPositionRule;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PoolAgreementFromRuleBridge {
    private PoolAgreementFromRuleBridge() {}

    public static Map<String, Double> summarizeCashPositionRulesForAgreement(List<CashPositionRule> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CashPositionRule item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<PoolAgreement> derivePoolAgreementsFromRule(List<CashPositionRule> items) {
        List<PoolAgreement> out = new ArrayList<>();
        for (CashPositionRule item : items) {
            PoolAgreement derived = PoolAgreements.newPoolAgreement(item.getCode() + "-plan", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String derivePoolAgreement(PoolAgreement item) {
        return CashPositionAuditPolicies.cashPositionAuditBucket(item.projectedLoad());
    }
}
