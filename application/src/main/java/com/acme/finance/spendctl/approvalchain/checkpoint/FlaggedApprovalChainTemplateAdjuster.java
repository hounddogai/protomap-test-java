package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.flags.Registry;

public record FlaggedApprovalChainTemplateAdjuster(
        Registry flags,
        String flag,
        double percent) implements ApprovalChainTemplateFactor {
    @Override
    public String describe() {
        return String.format("%s when %s is on", percent, flag);
    }

    @Override
    public double adjust(ApprovalChainTemplate item, double value) {
        if (!flags.enabled(flag, item.getCode())) {
            return value;
        }
        return value * (1.0 + percent / 100.0);
    }
}
