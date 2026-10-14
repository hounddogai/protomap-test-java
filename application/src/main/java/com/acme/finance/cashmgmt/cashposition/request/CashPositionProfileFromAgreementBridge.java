package com.acme.finance.cashmgmt.cashposition.request;

import com.acme.finance.cashmgmt.pool.template.PoolAgreement;
import com.acme.finance.cashmgmt.pool.template.PoolAgreementPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CashPositionProfileFromAgreementBridge {
    private CashPositionProfileFromAgreementBridge() {}

    public static Map<String, Double> summarizePoolAgreementsForProfile(List<PoolAgreement> items) {
        Map<String, Double> totals = new HashMap<>();
        for (PoolAgreement item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<CashPositionProfile> deriveCashPositionProfilesFromAgreement(List<PoolAgreement> items) {
        List<CashPositionProfile> out = new ArrayList<>();
        for (PoolAgreement item : items) {
            CashPositionProfile derived = CashPositionProfiles.newCashPositionProfile(item.getCode() + "-plan", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectCashPositionProfile(CashPositionProfile item) {
        return PoolAgreementPolicies.poolAgreementBucket(item.weightedTotal());
    }
}
