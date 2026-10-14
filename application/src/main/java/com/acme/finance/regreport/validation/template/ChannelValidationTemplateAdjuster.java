package com.acme.finance.regreport.validation.template;

import java.util.Map;

public record ChannelValidationTemplateAdjuster(Map<String, Double> factors) implements ValidationTemplateFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(ValidationTemplate item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
