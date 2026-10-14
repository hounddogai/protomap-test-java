package com.acme.finance.taxops.withholding.estimate;

import java.util.Map;

public record ChannelWithholdingDraftAdjuster(Map<String, Double> factors) implements WithholdingDraftStep {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(WithholdingDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
