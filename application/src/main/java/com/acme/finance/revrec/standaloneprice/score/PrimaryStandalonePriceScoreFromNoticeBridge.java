package com.acme.finance.revrec.standaloneprice.score;

import com.acme.finance.revrec.deferral.notice.DeferralNotice;
import com.acme.finance.revrec.deferral.notice.StrictDeferralAuditPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryStandalonePriceScoreFromNoticeBridge {
    private PrimaryStandalonePriceScoreFromNoticeBridge() {}

    public static Map<String, Double> summarizeDeferralNoticesForScore(List<DeferralNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DeferralNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryStandalonePriceScore> derivePrimaryStandalonePriceScoresFromNotice(List<DeferralNotice> items) {
        List<PrimaryStandalonePriceScore> out = new ArrayList<>();
        for (DeferralNotice item : items) {
            PrimaryStandalonePriceScore derived = PrimaryStandalonePriceScores.newPrimaryStandalonePriceScore(
                    item.getCode() + "-copy",
                    item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double assignPrimaryStandalonePriceScore(PrimaryStandalonePriceScore item) {
        return StrictDeferralAuditPolicies.strictDeferralAuditWeight(4, true);
    }
}
