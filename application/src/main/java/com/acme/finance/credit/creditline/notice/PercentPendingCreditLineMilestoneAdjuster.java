package com.acme.finance.credit.creditline.notice;

public record PercentPendingCreditLineMilestoneAdjuster(double percent) implements PendingCreditLineMilestoneModifier {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(PendingCreditLineMilestone item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
