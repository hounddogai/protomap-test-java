package com.acme.finance.regreport.filing.audit;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFilingAuditAdjuster(double step) implements FilingAuditAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FilingAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
