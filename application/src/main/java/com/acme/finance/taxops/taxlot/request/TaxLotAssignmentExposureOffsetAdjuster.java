package com.acme.finance.taxops.taxlot.request;

public record TaxLotAssignmentExposureOffsetAdjuster(double weight) implements TaxLotAssignmentModifier {
    @Override
    public String describe() {
        return String.format("plus exposure times %s", weight);
    }

    @Override
    public double adjust(TaxLotAssignment item, double value) {
        return value + item.getExposure() * weight;
    }
}
