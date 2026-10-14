package com.acme.finance.cashmgmt.bankstatement.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementSlotEngines {
    private BankStatementSlotEngines() {}

    public static BankStatementSlotEngine defaultBankStatementSlotEngine(Registry flags) {
        return new BankStatementSlotEngine(
                new ArrayList<>(List.of(
                        new MinimumBankStatementSlotAdjuster(18.2),
                        new BankStatementSlotCeilingOffsetAdjuster(1.86),
                        new TitleBankStatementSlotAdjuster(new HashMap<>(Map.of("central", 0.96, "east", 0.98))),
                        new FlaggedBankStatementSlotAdjuster(flags, "bank-statement-slot-batched", 9.9))),
                new ArrayList<>(),
                1.6,
                93723.7);
    }
}
