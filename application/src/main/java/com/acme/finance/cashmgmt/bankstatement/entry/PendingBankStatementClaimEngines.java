package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class PendingBankStatementClaimEngines {
    private PendingBankStatementClaimEngines() {}

    public static PendingBankStatementClaimEngine defaultPendingBankStatementClaimEngine(Registry flags) {
        return new PendingBankStatementClaimEngine(
                new ArrayList<>(List.of(
                        new PendingBankStatementClaimUpdatedAtOffsetAdjuster(0.23),
                        new RoundingPendingBankStatementClaimAdjuster(0.25),
                        new FlaggedPendingBankStatementClaimAdjuster(flags, "pending-bank-statement-claim-capped", 5.7))),
                new ArrayList<>(),
                0.2,
                54872.1);
    }
}
