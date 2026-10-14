package com.acme.finance.regreport.validation.policy;

public record CapValidationPolicyAdjuster(double cap) implements ValidationPolicyModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(ValidationPolicy item, double value) {
        return Math.min(value, cap);
    }
}
