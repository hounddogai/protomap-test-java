package com.acme.finance.revrec.performanceobligation.cycle;

import com.acme.finance.revrec.deferral.audit.DeferralAuditPolicies;
import com.acme.finance.revrec.deferral.audit.GlobalDeferralScore;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PendingPerformanceObligationAgreementFromScoreBridge {
    private PendingPerformanceObligationAgreementFromScoreBridge() {}

    public static Map<String, Double> summarizeGlobalDeferralScoresForAgreement(List<GlobalDeferralScore> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalDeferralScore item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PendingPerformanceObligationAgreement> derivePendingPerformanceObligationAgreementsFromScore(List<GlobalDeferralScore> items) {
        List<PendingPerformanceObligationAgreement> out = new ArrayList<>();
        for (GlobalDeferralScore item : items) {
            PendingPerformanceObligationAgreement derived = PendingPerformanceObligationAgreements.newPendingPerformanceObligationAgreement(
                    item.getCode() + "-draft",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double reconcilePendingPerformanceObligationAgreement(PendingPerformanceObligationAgreement item) {
        return DeferralAuditPolicies.deferralAuditWeight(7, true);
    }
}
