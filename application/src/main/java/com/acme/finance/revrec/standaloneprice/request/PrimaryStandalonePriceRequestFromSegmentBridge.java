package com.acme.finance.revrec.standaloneprice.request;

import com.acme.finance.revrec.deferral.adjustment.DefaultDeferralSegment;
import com.acme.finance.revrec.deferral.adjustment.DefaultDeferralSegmentPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PrimaryStandalonePriceRequestFromSegmentBridge {
    private PrimaryStandalonePriceRequestFromSegmentBridge() {}

    public static Map<String, Double> summarizeDefaultDeferralSegmentsForRequest(List<DefaultDeferralSegment> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultDeferralSegment item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedValue(), Double::sum);
        }
        return totals;
    }

    public static List<PrimaryStandalonePriceRequest> derivePrimaryStandalonePriceRequestsFromSegment(List<DefaultDeferralSegment> items) {
        List<PrimaryStandalonePriceRequest> out = new ArrayList<>();
        for (DefaultDeferralSegment item : items) {
            PrimaryStandalonePriceRequest derived = PrimaryStandalonePriceRequests.newPrimaryStandalonePriceRequest(
                    item.getCode() + "-plan",
                    item.label());
            out.add(derived);
        }
        return out;
    }

    public static String balancePrimaryStandalonePriceRequest(PrimaryStandalonePriceRequest item) {
        return DefaultDeferralSegmentPolicies.defaultDeferralSegmentBucket(item.projectedExposure());
    }
}
