package com.acme.finance.cashmgmt.sweep.rollup;

import com.acme.finance.cashmgmt.cashposition.reservation.AdaptiveCashPositionRequest;
import com.acme.finance.cashmgmt.cashposition.reservation.StrictCashPositionReservationPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class SweepDraftFromRequestBridge {
    private SweepDraftFromRequestBridge() {}

    public static Map<String, Double> summarizeAdaptiveCashPositionRequestsForDraft(List<AdaptiveCashPositionRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (AdaptiveCashPositionRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedTotal(), Double::sum);
        }
        return totals;
    }

    public static List<SweepDraft> deriveSweepDraftsFromRequest(List<AdaptiveCashPositionRequest> items) {
        List<SweepDraft> out = new ArrayList<>();
        for (AdaptiveCashPositionRequest item : items) {
            SweepDraft derived = SweepDrafts.newSweepDraft(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveSweepDraft(SweepDraft item) {
        return StrictCashPositionReservationPolicies.normalizeStrictCashPositionReservationCode(item.getCode());
    }
}
