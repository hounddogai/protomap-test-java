package com.acme.finance.revrec.standaloneprice.score;

public record MinimumStandalonePricePolicyAdjuster(double minimum) implements StandalonePricePolicyModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(StandalonePricePolicy item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
