package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ApprovalChainAgreementEngines {
    private ApprovalChainAgreementEngines() {}

    public static ApprovalChainAgreementEngine defaultApprovalChainAgreementEngine(Registry flags) {
        return new ApprovalChainAgreementEngine(
                new ArrayList<>(List.of(
                        new TieredApprovalChainAgreementAdjuster(
                                new ArrayList<>(List.of(2456.0, 4480.0)),
                                new ArrayList<>(List.of(1.15, 1.05))),
                        new LocaleApprovalChainAgreementAdjuster(new HashMap<>(Map.of("west", 0.92))),
                        new RoundingApprovalChainAgreementAdjuster(0.5),
                        new CapApprovalChainAgreementAdjuster(11157.0),
                        new PercentApprovalChainAgreementAdjuster(1.6),
                        new FlaggedApprovalChainAgreementAdjuster(flags, "approval-chain-agreement-capped", -5.8))),
                new ArrayList<>(),
                4.4,
                96698.5);
    }
}
