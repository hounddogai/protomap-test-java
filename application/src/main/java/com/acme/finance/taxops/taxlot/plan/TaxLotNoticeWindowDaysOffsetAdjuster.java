package com.acme.finance.taxops.taxlot.plan;

public record TaxLotNoticeWindowDaysOffsetAdjuster(double weight) implements TaxLotNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus window days times %s", weight);
    }

    @Override
    public double adjust(TaxLotNotice item, double value) {
        return value + (double) item.getWindowDays() * weight;
    }
}
