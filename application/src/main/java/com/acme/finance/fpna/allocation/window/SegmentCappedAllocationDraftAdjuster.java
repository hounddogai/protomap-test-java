package com.acme.finance.fpna.allocation.window;

import java.util.Map;

public record SegmentCappedAllocationDraftAdjuster(
        Map<String, Double> factors) implements CappedAllocationDraftModifier {
    @Override
    public String describe() {
        return "by segment";
    }

    @Override
    public double adjust(CappedAllocationDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
