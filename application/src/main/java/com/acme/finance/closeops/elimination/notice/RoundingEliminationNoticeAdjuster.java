package com.acme.finance.closeops.elimination.notice;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingEliminationNoticeAdjuster(double step) implements EliminationNoticeAdjuster {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(EliminationNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
