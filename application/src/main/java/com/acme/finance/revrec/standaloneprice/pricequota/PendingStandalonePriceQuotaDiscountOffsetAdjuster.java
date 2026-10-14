package com.acme.finance.revrec.standaloneprice.pricequota;

public record PendingStandalonePriceQuotaDiscountOffsetAdjuster(
        double weight) implements PendingStandalonePriceQuotaAdjuster {
    @Override
    public String describe() {
        return String.format("plus discount times %s", weight);
    }

    @Override
    public double adjust(PendingStandalonePriceQuota item, double value) {
        return value + item.getDiscount() * weight;
    }
}
