package com.acme.finance.regreport.attestation.window;

public record AttestationPolicyPrincipalOffsetAdjuster(double weight) implements AttestationPolicyAdjuster {
    @Override
    public String describe() {
        return String.format("plus principal times %s", weight);
    }

    @Override
    public double adjust(AttestationPolicy item, double value) {
        return value + item.getPrincipal() * weight;
    }
}
