package com.acme.finance.fpna.allocation.mapping;

public record MinimumAllocationMappingAdjuster(double minimum) implements AllocationMappingAdjuster {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(AllocationMapping item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
