package com.acme.finance.taxops.nexus.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusScoreAdjuster(double step) implements NexusScoreFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusScore item, double value) {
        return Numbers.roundTo(value, step);
    }
}
