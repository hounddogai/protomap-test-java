package com.acme.finance.taxops.taxlot.request;

public record CapTaxLotAssignmentAdjuster(double cap) implements TaxLotAssignmentModifier {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(TaxLotAssignment item, double value) {
        return Math.min(value, cap);
    }
}
