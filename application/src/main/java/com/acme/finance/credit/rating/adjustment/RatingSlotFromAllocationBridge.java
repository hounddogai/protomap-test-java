package com.acme.finance.credit.rating.adjustment;

import com.acme.finance.credit.exposure.manifest.ExposureAllocationPolicies;
import com.acme.finance.credit.exposure.manifest.TieredExposureAllocation;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RatingSlotFromAllocationBridge {
    private RatingSlotFromAllocationBridge() {}

    public static Map<String, Double> summarizeTieredExposureAllocationsForSlot(List<TieredExposureAllocation> items) {
        Map<String, Double> totals = new HashMap<>();
        for (TieredExposureAllocation item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.netVolume(), Double::sum);
        }
        return totals;
    }

    public static List<RatingSlot> deriveRatingSlotsFromAllocation(List<TieredExposureAllocation> items) {
        List<RatingSlot> out = new ArrayList<>();
        for (TieredExposureAllocation item : items) {
            RatingSlot derived = RatingSlots.newRatingSlot(item.getCode() + "-copy", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String matchRatingSlot(RatingSlot item) {
        return ExposureAllocationPolicies.classifyExposureAllocation(item.weightedVolume());
    }
}
