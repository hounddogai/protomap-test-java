package com.acme.finance.regreport.template.summary;

public record CapPrimaryTemplateScoreAdjuster(double cap) implements PrimaryTemplateScoreFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(PrimaryTemplateScore item, double value) {
        return Math.min(value, cap);
    }
}
