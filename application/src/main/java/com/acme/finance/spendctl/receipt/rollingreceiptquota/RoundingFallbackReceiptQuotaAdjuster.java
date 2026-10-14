package com.acme.finance.spendctl.receipt.rollingreceiptquota;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackReceiptQuotaAdjuster(double step) implements FallbackReceiptQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackReceiptQuota item, double value) {
        return Numbers.roundTo(value, step);
    }
}
