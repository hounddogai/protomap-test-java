package com.acme.finance.fpna.allocation.window;

public record MinimumCappedAllocationDraftAdjuster(double minimum) implements CappedAllocationDraftModifier {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(CappedAllocationDraft item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
