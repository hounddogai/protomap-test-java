package com.acme.finance.spendctl.approvalchain.assignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainRuleEngines {
    private ApprovalChainRuleEngines() {}

    public static ApprovalChainRuleEngine defaultApprovalChainRuleEngine(Registry flags) {
        return new ApprovalChainRuleEngine(
                new ArrayList<>(List.of(
                        new MinimumApprovalChainRuleAdjuster(22.0),
                        new FlaggedApprovalChainRuleAdjuster(flags, "approval-chain-rule-capped", 6.8),
                        new ApprovalChainRuleBookingDateOffsetAdjuster(0.7),
                        new CapApprovalChainRuleAdjuster(16645.0),
                        new TitleApprovalChainRuleAdjuster(new HashMap<>(Map.of("south", 0.98, "online", 1.32))),
                        new RoundingApprovalChainRuleAdjuster(0.05))),
                new ArrayList<>(),
                0.1,
                55040.2);
    }
}
