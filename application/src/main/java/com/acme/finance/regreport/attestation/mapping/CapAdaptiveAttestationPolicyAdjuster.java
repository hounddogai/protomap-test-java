package com.acme.finance.regreport.attestation.mapping;

public record CapAdaptiveAttestationPolicyAdjuster(double cap) implements AdaptiveAttestationPolicyModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(AdaptiveAttestationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
