package com.acme.finance.regreport.template.allocation;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingTemplateAllocationAdjuster(double step) implements TemplateAllocationAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(TemplateAllocation item, double value) {
        return Numbers.roundTo(value, step);
    }
}
