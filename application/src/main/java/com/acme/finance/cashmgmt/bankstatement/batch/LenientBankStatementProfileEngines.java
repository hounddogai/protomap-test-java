package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class LenientBankStatementProfileEngines {
    private LenientBankStatementProfileEngines() {}

    public static LenientBankStatementProfileEngine defaultLenientBankStatementProfileEngine(Registry flags) {
        return new LenientBankStatementProfileEngine(
                new ArrayList<>(List.of(
                        new FlaggedLenientBankStatementProfileAdjuster(flags, "lenient-bank-statement-profile-batched", 0.9),
                        new CapLenientBankStatementProfileAdjuster(19473.0),
                        new RoundingLenientBankStatementProfileAdjuster(0.1))),
                new ArrayList<>(),
                4.0,
                51140.7);
    }
}
