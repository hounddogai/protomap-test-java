package com.acme.finance.credit.creditline.lineplan;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingCreditLineAuditAdjuster(double step) implements CreditLineAuditStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(CreditLineAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
