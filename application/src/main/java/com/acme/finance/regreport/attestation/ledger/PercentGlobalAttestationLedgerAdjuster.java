package com.acme.finance.regreport.attestation.ledger;

public record PercentGlobalAttestationLedgerAdjuster(double percent) implements GlobalAttestationLedgerModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(GlobalAttestationLedger item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
