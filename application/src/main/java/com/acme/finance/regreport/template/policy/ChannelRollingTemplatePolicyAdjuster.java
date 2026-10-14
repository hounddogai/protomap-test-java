package com.acme.finance.regreport.template.policy;

import java.util.Map;

public record ChannelRollingTemplatePolicyAdjuster(Map<String, Double> factors) implements RollingTemplatePolicyFactor {
    @Override
    public String describe() {
        return "by channel";
    }

    @Override
    public double adjust(RollingTemplatePolicy item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
