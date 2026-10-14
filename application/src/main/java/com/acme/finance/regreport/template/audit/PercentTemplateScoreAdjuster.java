package com.acme.finance.regreport.template.audit;

public record PercentTemplateScoreAdjuster(double percent) implements TemplateScoreAdjuster {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(TemplateScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
