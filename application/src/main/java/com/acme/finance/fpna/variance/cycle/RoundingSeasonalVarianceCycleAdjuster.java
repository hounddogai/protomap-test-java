package com.acme.finance.fpna.variance.cycle;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingSeasonalVarianceCycleAdjuster(double step) implements SeasonalVarianceCycleModifier {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(SeasonalVarianceCycle item, double value) {
        return Numbers.roundTo(value, step);
    }
}
