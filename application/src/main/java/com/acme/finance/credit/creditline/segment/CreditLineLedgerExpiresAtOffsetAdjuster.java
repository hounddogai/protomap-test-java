package com.acme.finance.credit.creditline.segment;

public record CreditLineLedgerExpiresAtOffsetAdjuster(double weight) implements CreditLineLedgerFactor {
    @Override
    public String describe() {
        return String.format("plus expires at times %s", weight);
    }

    @Override
    public double adjust(CreditLineLedger item, double value) {
        return value + (double) item.getExpiresAt() * weight;
    }
}
