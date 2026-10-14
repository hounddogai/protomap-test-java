package com.acme.finance.fpna.variance.cycle;

public record PercentSeasonalVarianceCycleAdjuster(double percent) implements SeasonalVarianceCycleModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(SeasonalVarianceCycle item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
