package com.acme.finance.leasing.rightofuse.manifest;

import com.acme.finance.leasing.remeasurement.adjustment.PendingRemeasurementProposalPolicies;
import com.acme.finance.leasing.remeasurement.adjustment.RemeasurementForecast;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RightOfUseNoticeFromForecastBridge {
    private RightOfUseNoticeFromForecastBridge() {}

    public static Map<String, Double> summarizeRemeasurementForecastsForNotice(List<RemeasurementForecast> items) {
        Map<String, Double> totals = new HashMap<>();
        for (RemeasurementForecast item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RightOfUseNotice> deriveRightOfUseNoticesFromForecast(List<RemeasurementForecast> items) {
        List<RightOfUseNotice> out = new ArrayList<>();
        for (RemeasurementForecast item : items) {
            RightOfUseNotice derived = RightOfUseNotices.newRightOfUseNotice(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String estimateRightOfUseNotice(RightOfUseNotice item) {
        return PendingRemeasurementProposalPolicies.normalizePendingRemeasurementProposalCode(item.getCode());
    }
}
