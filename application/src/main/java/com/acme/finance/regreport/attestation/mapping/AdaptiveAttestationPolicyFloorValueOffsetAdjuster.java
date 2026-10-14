package com.acme.finance.regreport.attestation.mapping;

public record AdaptiveAttestationPolicyFloorValueOffsetAdjuster(
        double weight) implements AdaptiveAttestationPolicyModifier {
    @Override
    public String describe() {
        return String.format("plus floor value times %s", weight);
    }

    @Override
    public double adjust(AdaptiveAttestationPolicy item, double value) {
        return value + item.getFloorValue() * weight;
    }
}
