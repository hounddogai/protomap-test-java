package com.acme.finance.regreport.attestation.mapping;

public record MinimumAdaptiveAttestationPolicyAdjuster(double minimum) implements AdaptiveAttestationPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AdaptiveAttestationPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
