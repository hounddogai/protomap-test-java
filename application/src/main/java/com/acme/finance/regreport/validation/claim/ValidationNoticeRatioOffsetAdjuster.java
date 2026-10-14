package com.acme.finance.regreport.validation.claim;

public record ValidationNoticeRatioOffsetAdjuster(double weight) implements ValidationNoticeFactor {
    @Override
    public String describe() {
        return String.format("plus ratio times %s", weight);
    }

    @Override
    public double adjust(ValidationNotice item, double value) {
        return value + item.getRatio() * weight;
    }
}
