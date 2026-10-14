package com.acme.finance.spendctl.approvalchain.assignment;

public record MinimumApprovalChainNoticeAdjuster(double minimum) implements ApprovalChainNoticeFactor {
    @Override
    public String describe() {
        return String.format("at least %s", minimum);
    }

    @Override
    public double adjust(ApprovalChainNotice item, double value) {
        if (value < minimum) {
            return minimum;
        }
        return value;
    }
}
