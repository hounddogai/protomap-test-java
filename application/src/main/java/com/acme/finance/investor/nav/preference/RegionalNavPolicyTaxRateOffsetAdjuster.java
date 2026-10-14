package com.acme.finance.investor.nav.preference;

public record RegionalNavPolicyTaxRateOffsetAdjuster(double weight) implements RegionalNavPolicyModifier {
    @Override
    public String describe() {
        return String.format("plus tax rate times %s", weight);
    }

    @Override
    public double adjust(RegionalNavPolicy item, double value) {
        return value + item.getTaxRate() * weight;
    }
}
