package com.acme.finance.regreport.template.summary;

public record PercentPrimaryTemplateScoreAdjuster(double percent) implements PrimaryTemplateScoreFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PrimaryTemplateScore item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
