package com.acme.finance.revrec.contract.score;

public record CapFallbackContractNoticeAdjuster(double cap) implements FallbackContractNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("cap at %s", cap);
    }

    @Override
    public double adjust(FallbackContractNotice item, double value) {
        return Math.min(value, cap);
    }
}
