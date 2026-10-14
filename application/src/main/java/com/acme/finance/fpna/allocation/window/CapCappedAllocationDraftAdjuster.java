package com.acme.finance.fpna.allocation.window;

public record CapCappedAllocationDraftAdjuster(double cap) implements CappedAllocationDraftModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(CappedAllocationDraft item, double value) {
        return Math.min(value, cap);
    }
}
