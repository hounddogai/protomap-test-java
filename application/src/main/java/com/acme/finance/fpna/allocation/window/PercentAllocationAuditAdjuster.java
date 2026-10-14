package com.acme.finance.fpna.allocation.window;

public record PercentAllocationAuditAdjuster(double percent) implements AllocationAuditStep {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(AllocationAudit item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
