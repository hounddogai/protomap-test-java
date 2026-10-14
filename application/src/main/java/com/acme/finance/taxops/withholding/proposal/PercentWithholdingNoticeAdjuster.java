package com.acme.finance.taxops.withholding.proposal;

public record PercentWithholdingNoticeAdjuster(double percent) implements WithholdingNoticeModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(WithholdingNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
