package com.acme.finance.regreport.statutoryreturn.group;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingStatutoryReturnAuditAdjuster(double step) implements StatutoryReturnAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(StatutoryReturnAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
