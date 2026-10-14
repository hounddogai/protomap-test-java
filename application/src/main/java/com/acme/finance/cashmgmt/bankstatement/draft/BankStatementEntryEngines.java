package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementEntryEngines {
    private BankStatementEntryEngines() {}

    public static BankStatementEntryEngine defaultBankStatementEntryEngine(Registry flags) {
        return new BankStatementEntryEngine(
                new ArrayList<>(List.of(
                        new CapBankStatementEntryAdjuster(2132.0),
                        new TieredBankStatementEntryAdjuster(
                                new ArrayList<>(List.of(5996.0, 7385.0, 7868.0)),
                                new ArrayList<>(List.of(0.93, 0.87, 1.19))),
                        new ChannelBankStatementEntryAdjuster(new HashMap<>(Map.of("central", 1.0))),
                        new FlaggedBankStatementEntryAdjuster(flags, "bank-statement-entry-seasonal", -0.3),
                        new RoundingBankStatementEntryAdjuster(5.0),
                        new BankStatementEntryVersionOffsetAdjuster(1.39))),
                new ArrayList<>(),
                3.7,
                94483.9);
    }
}
