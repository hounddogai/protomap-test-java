package com.acme.finance.taxops.withholding.schedule;

public record PercentWithholdingPolicyAdjuster(double percent) implements WithholdingPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
