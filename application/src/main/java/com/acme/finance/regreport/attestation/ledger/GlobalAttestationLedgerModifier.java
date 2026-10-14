package com.acme.finance.regreport.attestation.ledger;

/** One step of the global attestation ledger calculation. */
public interface GlobalAttestationLedgerModifier {
    String describe();

    double adjust(GlobalAttestationLedger item, double value);
}
