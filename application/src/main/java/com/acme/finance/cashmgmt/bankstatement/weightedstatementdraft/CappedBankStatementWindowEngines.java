package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class CappedBankStatementWindowEngines {
    private CappedBankStatementWindowEngines() {}

    public static CappedBankStatementWindowEngine defaultCappedBankStatementWindowEngine(Registry flags) {
        return new CappedBankStatementWindowEngine(
                new ArrayList<>(List.of(
                        new NameCappedBankStatementWindowAdjuster(
                                new HashMap<>(Map.of("online", 0.87, "west", 1.11, "retail", 1.11))),
                        new RoundingCappedBankStatementWindowAdjuster(0.5),
                        new FlaggedCappedBankStatementWindowAdjuster(flags, "capped-bank-statement-window-lenient", 0.1),
                        new PercentCappedBankStatementWindowAdjuster(8.0),
                        new CapCappedBankStatementWindowAdjuster(12510.0))),
                new ArrayList<>(),
                4.4,
                95866.0);
    }
}
