package com.acme.finance.regreport.template.summary;

import java.util.Map;

public record TitlePrimaryTemplateScoreAdjuster(Map<String, Double> factors) implements PrimaryTemplateScoreFactor {
    @Override
    public String describe() {
        return "by title";
    }

    @Override
    public double adjust(PrimaryTemplateScore item, double value) {
        Double factor = factors.get(item.groupKey());
        if (factor == null) {
            return value;
        }
        return value * factor;
    }
}
