package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.numbers.Numbers;

public record RoundingApprovalChainNoticeAdjuster(double step) implements ApprovalChainNoticeFactor {
    @Override
    public String describe() {
        return String.format("round to %s", step);
    }

    @Override
    public double adjust(ApprovalChainNotice item, double value) {
        return Numbers.roundTo(value, step);
    }
}
