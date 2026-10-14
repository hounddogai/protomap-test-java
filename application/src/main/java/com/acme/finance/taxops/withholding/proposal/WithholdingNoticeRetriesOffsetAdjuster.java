package com.acme.finance.taxops.withholding.proposal;

public record WithholdingNoticeRetriesOffsetAdjuster(double weight) implements WithholdingNoticeModifier {
    @Override
    public String describe() {
        return String.format("plus retries times %s", weight);
    }

    @Override
    public double adjust(WithholdingNotice item, double value) {
        return value + (double) item.getRetries() * weight;
    }
}
