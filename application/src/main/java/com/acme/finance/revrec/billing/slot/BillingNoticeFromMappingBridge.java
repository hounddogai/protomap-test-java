package com.acme.finance.revrec.billing.slot;

import com.acme.finance.revrec.standaloneprice.target.StandalonePriceMapping;
import com.acme.finance.revrec.standaloneprice.target.StandalonePriceMilestonePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class BillingNoticeFromMappingBridge {
    private BillingNoticeFromMappingBridge() {}

    public static Map<String, Double> summarizeStandalonePriceMappingsForNotice(List<StandalonePriceMapping> items) {
        Map<String, Double> totals = new HashMap<>();
        for (StandalonePriceMapping item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<BillingNotice> deriveBillingNoticesFromMapping(List<StandalonePriceMapping> items) {
        List<BillingNotice> out = new ArrayList<>();
        for (StandalonePriceMapping item : items) {
            BillingNotice derived = BillingNotices.newBillingNotice(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String settleBillingNotice(BillingNotice item) {
        return StandalonePriceMilestonePolicies.normalizeStandalonePriceMilestoneCode(item.getCode());
    }
}
