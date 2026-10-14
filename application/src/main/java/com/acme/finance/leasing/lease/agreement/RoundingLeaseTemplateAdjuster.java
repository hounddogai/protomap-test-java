package com.acme.finance.leasing.lease.agreement;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingLeaseTemplateAdjuster(double step) implements LeaseTemplateFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(LeaseTemplate item, double value) {
        return Numbers.roundTo(value, step);
    }
}
