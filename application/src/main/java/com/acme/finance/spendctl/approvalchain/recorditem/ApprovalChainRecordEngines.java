package com.acme.finance.spendctl.approvalchain.recorditem;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ApprovalChainRecordEngines {
    private ApprovalChainRecordEngines() {}

    public static ApprovalChainRecordEngine defaultApprovalChainRecordEngine(Registry flags) {
        return new ApprovalChainRecordEngine(
                new ArrayList<>(List.of(
                        new ApprovalChainRecordApprovalLimitOffsetAdjuster(0.51),
                        new RoundingApprovalChainRecordAdjuster(0.1),
                        new MinimumApprovalChainRecordAdjuster(48.0),
                        new CapApprovalChainRecordAdjuster(49689.0),
                        new FlaggedApprovalChainRecordAdjuster(flags, "approval-chain-record-seasonal", -5.9))),
                new ArrayList<>(),
                0.5,
                40334.7);
    }
}
