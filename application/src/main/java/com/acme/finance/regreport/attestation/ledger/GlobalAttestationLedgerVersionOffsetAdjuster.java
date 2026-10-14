package com.acme.finance.regreport.attestation.ledger;

public record GlobalAttestationLedgerVersionOffsetAdjuster(double weight) implements GlobalAttestationLedgerModifier {
    @Override
    public String describe() {
        return String.format("plus version times %s", weight);
    }

    @Override
    public double adjust(GlobalAttestationLedger item, double value) {
        return value + (double) item.getVersion() * weight;
    }
}
