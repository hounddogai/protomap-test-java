package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class StrictApprovalChainQuotaEngines {
    private StrictApprovalChainQuotaEngines() {}

    public static StrictApprovalChainQuotaEngine defaultStrictApprovalChainQuotaEngine(Registry flags) {
        return new StrictApprovalChainQuotaEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictApprovalChainQuotaAdjuster(flags, "strict-approval-chain-quota-default", -3.8),
                        new MinimumStrictApprovalChainQuotaAdjuster(20.0),
                        new CapStrictApprovalChainQuotaAdjuster(17824.0))),
                new ArrayList<>(),
                0.0,
                44279.9);
    }
}
