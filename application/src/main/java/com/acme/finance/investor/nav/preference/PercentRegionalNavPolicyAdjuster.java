package com.acme.finance.investor.nav.preference;

public record PercentRegionalNavPolicyAdjuster(double percent) implements RegionalNavPolicyModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(RegionalNavPolicy item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
