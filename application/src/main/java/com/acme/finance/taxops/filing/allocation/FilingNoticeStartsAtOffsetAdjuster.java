package com.acme.finance.taxops.filing.allocation;

public record FilingNoticeStartsAtOffsetAdjuster(double weight) implements FilingNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus starts at times %s", weight);
    }

    @Override
    public double adjust(FilingNotice item, double value) {
        return value + (double) item.getStartsAt() * weight;
    }
}
