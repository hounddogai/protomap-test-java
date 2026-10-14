package com.acme.finance.spendctl.approvalchain.chainassignment;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainPolicyEngines {
    private ApprovalChainPolicyEngines() {}

    public static ApprovalChainPolicyEngine defaultApprovalChainPolicyEngine(Registry flags) {
        return new ApprovalChainPolicyEngine(
                new ArrayList<>(List.of(
                        new CapApprovalChainPolicyAdjuster(12934.0),
                        new RoundingApprovalChainPolicyAdjuster(0.5),
                        new TieredApprovalChainPolicyAdjuster(
                                new ArrayList<>(List.of(1470.0, 2053.0, 2504.0, 5677.0)),
                                new ArrayList<>(List.of(0.8, 1.13, 1.19, 0.81))),
                        new FlaggedApprovalChainPolicyAdjuster(flags, "approval-chain-policy-global", 8.4),
                        new ChannelApprovalChainPolicyAdjuster(new HashMap<>(Map.of("north", 1.32, "west", 1.11))),
                        new PercentApprovalChainPolicyAdjuster(-2.8))),
                new ArrayList<>(),
                3.2,
                68877.1);
    }
}
