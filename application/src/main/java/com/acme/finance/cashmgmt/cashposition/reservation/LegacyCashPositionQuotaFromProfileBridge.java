package com.acme.finance.cashmgmt.cashposition.reservation;

import com.acme.finance.cashmgmt.bankstatement.metric.GlobalBankStatementMetricPolicies;
import com.acme.finance.cashmgmt.bankstatement.metric.GlobalBankStatementProfile;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LegacyCashPositionQuotaFromProfileBridge {
    private LegacyCashPositionQuotaFromProfileBridge() {}

    public static Map<String, Double> summarizeGlobalBankStatementProfilesForQuota(List<GlobalBankStatementProfile> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalBankStatementProfile item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<LegacyCashPositionQuota> deriveLegacyCashPositionQuotasFromProfile(List<GlobalBankStatementProfile> items) {
        List<LegacyCashPositionQuota> out = new ArrayList<>();
        for (GlobalBankStatementProfile item : items) {
            LegacyCashPositionQuota derived = LegacyCashPositionQuotas.newLegacyCashPositionQuota(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String splitLegacyCashPositionQuota(LegacyCashPositionQuota item) {
        return GlobalBankStatementMetricPolicies.normalizeGlobalBankStatementMetricCode(item.getCode());
    }
}
