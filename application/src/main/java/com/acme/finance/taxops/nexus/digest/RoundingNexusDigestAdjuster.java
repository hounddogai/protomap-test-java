package com.acme.finance.taxops.nexus.digest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingNexusDigestAdjuster(double step) implements NexusDigestStep {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(NexusDigest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
