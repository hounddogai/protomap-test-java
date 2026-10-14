package com.acme.finance.taxops.nexus.schedule;

public record PendingNexusMappingApprovalLimitOffsetAdjuster(double weight) implements PendingNexusMappingStep {
    @Override
    public String describe() {
        return String.format("plus approval limit times %s", weight);
    }

    @Override
    public double adjust(PendingNexusMapping item, double value) {
        return value + item.getApprovalLimit() * weight;
    }
}
