package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.closeops.accrual.milestone.LegacyAccrualNotice;
import com.acme.finance.closeops.accrual.milestone.LegacyAccrualNoticePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class EliminationSegmentFromNoticeBridge {
    private EliminationSegmentFromNoticeBridge() {}

    public static Map<String, Double> summarizeLegacyAccrualNoticesForSegment(List<LegacyAccrualNotice> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LegacyAccrualNotice item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<EliminationSegment> deriveEliminationSegmentsFromNotice(List<LegacyAccrualNotice> items) {
        List<EliminationSegment> out = new ArrayList<>();
        for (LegacyAccrualNotice item : items) {
            EliminationSegment derived = EliminationSegments.newEliminationSegment(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String projectEliminationSegment(EliminationSegment item) {
        return LegacyAccrualNoticePolicies.normalizeLegacyAccrualNoticeCode(item.getCode());
    }
}
