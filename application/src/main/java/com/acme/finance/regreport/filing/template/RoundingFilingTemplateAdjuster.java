package com.acme.finance.regreport.filing.template;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingTemplateAdjuster(double step) implements FilingTemplateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
