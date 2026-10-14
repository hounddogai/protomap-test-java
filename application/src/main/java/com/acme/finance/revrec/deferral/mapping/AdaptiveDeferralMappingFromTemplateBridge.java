package com.acme.finance.revrec.deferral.mapping;

import com.acme.finance.revrec.standaloneprice.pricewindow.CappedStandalonePriceTemplate;
import com.acme.finance.revrec.standaloneprice.pricewindow.StrictStandalonePriceVariancePolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class AdaptiveDeferralMappingFromTemplateBridge {
    private AdaptiveDeferralMappingFromTemplateBridge() {}

    public static Map<String, Double> summarizeCappedStandalonePriceTemplatesForMapping(List<CappedStandalonePriceTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CappedStandalonePriceTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.adjustedVolume(), Double::sum);
        }
        return totals;
    }

    public static List<AdaptiveDeferralMapping> deriveAdaptiveDeferralMappingsFromTemplate(List<CappedStandalonePriceTemplate> items) {
        List<AdaptiveDeferralMapping> out = new ArrayList<>();
        for (CappedStandalonePriceTemplate item : items) {
            AdaptiveDeferralMapping derived = AdaptiveDeferralMappings.newAdaptiveDeferralMapping(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String planAdaptiveDeferralMapping(AdaptiveDeferralMapping item) {
        return StrictStandalonePriceVariancePolicies.normalizeStrictStandalonePriceVarianceCode(item.getCode());
    }
}
