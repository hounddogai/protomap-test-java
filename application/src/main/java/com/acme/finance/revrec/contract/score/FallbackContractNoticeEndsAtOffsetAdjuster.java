package com.acme.finance.revrec.contract.score;

public record FallbackContractNoticeEndsAtOffsetAdjuster(double weight) implements FallbackContractNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("plus ends at times %s", weight);
    }

    @Override
    public double adjust(FallbackContractNotice item, double value) {
        return value + (double) item.getEndsAt() * weight;
    }
}
