package com.acme.finance.revrec.billing.billingsegment;

import com.acme.finance.revrec.standaloneprice.metric.StandalonePriceProposalPolicies;
import com.acme.finance.revrec.standaloneprice.metric.StandalonePriceRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class StrictBillingSlotFromRequestBridge {
    private StrictBillingSlotFromRequestBridge() {}

    public static Map<String, Double> summarizeStandalonePriceRequestsForSlot(List<StandalonePriceRequest> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceRequest item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.weightedExposure(), Double::sum);
        }
        return totals;
    }

    public static List<StrictBillingSlot> deriveStrictBillingSlotsFromRequest(List<StandalonePriceRequest> items) {
        List<StrictBillingSlot> out = new ArrayList<>();
        for (StandalonePriceRequest item : items) {
            StrictBillingSlot derived = StrictBillingSlots.newStrictBillingSlot(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double estimateStrictBillingSlot(StrictBillingSlot item) {
        return StandalonePriceProposalPolicies.standalonePriceProposalWeight(9, true);
    }
}
