package com.acme.finance.taxops.withholding.schedule;

public record CapWithholdingPolicyAdjuster(double cap) implements WithholdingPolicyModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(WithholdingPolicy item, double value) {
        return Math.min(value, cap);
    }
}
