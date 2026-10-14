package com.acme.finance.revrec.standaloneprice.pricemanifest;

import com.acme.finance.revrec.performanceobligation.exception.AdaptivePerformanceObligationClaimPolicies;
import com.acme.finance.revrec.performanceobligation.exception.GlobalPerformanceObligationException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class LenientStandalonePriceSlotFromExceptionBridge {
    private LenientStandalonePriceSlotFromExceptionBridge() {}

    public static Map<String, Double> summarizeGlobalPerformanceObligationExceptionsForSlot(List<GlobalPerformanceObligationException> items) {
        Map<String, Double> totals = new HashMap<>();
        for (GlobalPerformanceObligationException item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<LenientStandalonePriceSlot> deriveLenientStandalonePriceSlotsFromException(List<GlobalPerformanceObligationException> items) {
        List<LenientStandalonePriceSlot> out = new ArrayList<>();
        for (GlobalPerformanceObligationException item : items) {
            LenientStandalonePriceSlot derived = LenientStandalonePriceSlots.newLenientStandalonePriceSlot(item.getCode() + "-next", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String scoreLenientStandalonePriceSlot(LenientStandalonePriceSlot item) {
        return AdaptivePerformanceObligationClaimPolicies.classifyAdaptivePerformanceObligationClaim(
                item.effectiveVolume());
    }
}
