package com.acme.finance.revrec.contract.score;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingFallbackContractNoticeAdjuster(double step) implements FallbackContractNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(FallbackContractNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
