package com.acme.finance.spendctl.approvalchain.request;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainScheduleEngines {
    private ApprovalChainScheduleEngines() {}

    public static ApprovalChainScheduleEngine defaultApprovalChainScheduleEngine(Registry flags) {
        return new ApprovalChainScheduleEngine(
                new ArrayList<>(List.of(
                        new TieredApprovalChainScheduleAdjuster(
                                new ArrayList<>(List.of(493.0, 4884.0, 6607.0)),
                                new ArrayList<>(List.of(0.99, 1.05, 1.11))),
                        new FlaggedApprovalChainScheduleAdjuster(flags, "approval-chain-schedule-pending", -2.4),
                        new RoundingApprovalChainScheduleAdjuster(0.05))),
                new ArrayList<>(),
                3.3,
                78907.9);
    }
}
