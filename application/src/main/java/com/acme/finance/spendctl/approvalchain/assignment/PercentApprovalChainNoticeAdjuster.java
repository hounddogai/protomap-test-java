package com.acme.finance.spendctl.approvalchain.assignment;

public record PercentApprovalChainNoticeAdjuster(double percent) implements ApprovalChainNoticeFactor {
    @Override
    public String describe() {
        return String.format("%s%% change", percent);
    }

    @Override
    public double adjust(ApprovalChainNotice item, double value) {
        return value * (1.0 + percent / 100.0);
    }
}
