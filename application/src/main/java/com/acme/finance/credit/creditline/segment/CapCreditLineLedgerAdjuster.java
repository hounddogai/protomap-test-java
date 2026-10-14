package com.acme.finance.credit.creditline.segment;

public record CapCreditLineLedgerAdjuster(double cap) implements CreditLineLedgerFactor {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CreditLineLedger item, double value) {
        return Math.min(value, cap);
    }
}
