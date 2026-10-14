package com.acme.finance.investor.nav.preference;

public record MinimumRegionalNavPolicyAdjuster(double minimum) implements RegionalNavPolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(RegionalNavPolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
