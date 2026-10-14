package com.acme.finance.cashmgmt.bankstatement.weightedstatementdraft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class StrictBankStatementDraftEngines {
    private StrictBankStatementDraftEngines() {}

    public static StrictBankStatementDraftEngine defaultStrictBankStatementDraftEngine(Registry flags) {
        return new StrictBankStatementDraftEngine(
                new ArrayList<>(List.of(
                        new FlaggedStrictBankStatementDraftAdjuster(flags, "strict-bank-statement-draft-fallback", -3.2),
                        new CategoryStrictBankStatementDraftAdjuster(new HashMap<>(Map.of("south", 0.73))),
                        new MinimumStrictBankStatementDraftAdjuster(5.2),
                        new TieredStrictBankStatementDraftAdjuster(
                                new ArrayList<>(List.of(7211.0, 8394.0)),
                                new ArrayList<>(List.of(0.87, 0.91))),
                        new CapStrictBankStatementDraftAdjuster(37620.0))),
                new ArrayList<>(),
                3.3,
                51269.9);
    }
}
