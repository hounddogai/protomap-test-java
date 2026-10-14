package com.acme.finance.regreport.template.rule;

public record StrictTemplateScoreVersionOffsetAdjuster(double weight) implements StrictTemplateScoreModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(StrictTemplateScore item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
