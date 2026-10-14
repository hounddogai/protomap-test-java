package com.acme.finance.fpna.allocation.manifest;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingAllocationManifestAdjuster(double step) implements AllocationManifestFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(AllocationManifest item, double value) {
        return Numbers.roundTo(value, step);
    }
}
