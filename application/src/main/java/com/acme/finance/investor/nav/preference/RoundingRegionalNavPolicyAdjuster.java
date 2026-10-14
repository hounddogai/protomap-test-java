package com.acme.finance.investor.nav.preference;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingRegionalNavPolicyAdjuster(double step) implements RegionalNavPolicyModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(RegionalNavPolicy item, double value) {
        return Numbers.roundTo(value, step);
    }
}
