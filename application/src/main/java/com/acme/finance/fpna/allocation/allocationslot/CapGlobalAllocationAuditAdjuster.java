package com.acme.finance.fpna.allocation.allocationslot;

public record CapGlobalAllocationAuditAdjuster(double cap) implements GlobalAllocationAuditAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(GlobalAllocationAudit item, double value) {
        return Math.min(value, cap);
    }
}
