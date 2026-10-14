package com.acme.finance.taxops.taxreturn.window;

public record GlobalTaxReturnPolicyTaxRateOffsetAdjuster(double weight) implements GlobalTaxReturnPolicyModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(GlobalTaxReturnPolicy item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
