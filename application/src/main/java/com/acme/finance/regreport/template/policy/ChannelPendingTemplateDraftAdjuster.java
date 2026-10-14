package com.acme.finance.regreport.template.policy;

import java.util.Map;

public record ChannelPendingTemplateDraftAdjuster(Map<String, Double> factors) implements PendingTemplateDraftAdjuster {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(PendingTemplateDraft item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
