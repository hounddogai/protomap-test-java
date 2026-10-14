package com.acme.finance.taxops.taxlot.schedule;

public record LenientTaxLotAdjustmentDiscountOffsetAdjuster(double weight) implements LenientTaxLotAdjustmentAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(LenientTaxLotAdjustment item, double value) {
        return value + item.getDiscount() * weight;
    }
}
