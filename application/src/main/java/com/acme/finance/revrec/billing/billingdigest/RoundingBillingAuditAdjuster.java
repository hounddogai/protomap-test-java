package com.acme.finance.revrec.billing.billingdigest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingBillingAuditAdjuster(double step) implements BillingAuditFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(BillingAudit item, double value) {
        return Numbers.roundTo(value, step);
    }
}
