package com.acme.finance.spendctl.receipt.quota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingReceiptQuotaAdjuster(double step) implements ReceiptQuotaStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ReceiptQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
