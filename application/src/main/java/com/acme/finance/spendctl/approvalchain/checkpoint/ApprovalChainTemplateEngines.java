package com.acme.finance.spendctl.approvalchain.checkpoint;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainTemplateEngines {
    private ApprovalChainTemplateEngines() {}

    public static ApprovalChainTemplateEngine defaultApprovalChainTemplateEngine(Registry flags) {
        return new ApprovalChainTemplateEngine(
                new ArrayList<>(List.of(
                        new FlaggedApprovalChainTemplateAdjuster(flags, "approval-chain-template-default", -1.1),
                        new CapApprovalChainTemplateAdjuster(7381.0),
                        new MinimumApprovalChainTemplateAdjuster(8.6),
                        new PercentApprovalChainTemplateAdjuster(-4.3),
                        new ApprovalChainTemplateMarginOffsetAdjuster(1.2))),
                new ArrayList<>(),
                1.0,
                73418.4);
    }
}
