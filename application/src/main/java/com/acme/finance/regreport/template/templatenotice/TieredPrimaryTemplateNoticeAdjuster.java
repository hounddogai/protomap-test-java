package com.acme.finance.regreport.template.templatenotice;

import java.util.List;

public record TieredPrimaryTemplateNoticeAdjuster(
        List<Double> bounds,
        List<Double> rates) implements PrimaryTemplateNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s tiers", bounds.size());
    }

    @Override
    public double adjust(PrimaryTemplateNotice item, double value) {
        for (int index = 0; index < bounds.size(); index++) {
            if (value <= bounds.get(index) && index < rates.size()) {
                return value * rates.get(index);
            }
        }
        return value;
    }
}
