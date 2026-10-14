package com.acme.finance.regreport.attestation.mapping;

/** One step of the adaptive attestation policy calculation. */
public interface AdaptiveAttestationPolicyModifier {
    String describe();

    double adjust(AdaptiveAttestationPolicy item, double value);
}
