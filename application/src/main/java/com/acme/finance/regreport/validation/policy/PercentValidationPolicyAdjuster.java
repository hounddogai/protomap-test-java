package com.acme.finance.regreport.validation.policy;

public record PercentValidationPolicyAdjuster(double percent) implements ValidationPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ValidationPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
