package com.acme.finance.regreport.attestation.ledger;

/** One step of the default attestation rule calculation. */
public interface DefaultAttestationRuleModifier {
    String describe();

    double adjust(DefaultAttestationRule item, double value);
}
