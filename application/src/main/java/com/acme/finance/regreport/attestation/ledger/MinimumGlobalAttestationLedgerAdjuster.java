package com.acme.finance.regreport.attestation.ledger;

public record MinimumGlobalAttestationLedgerAdjuster(double minimum) implements GlobalAttestationLedgerModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(GlobalAttestationLedger item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
