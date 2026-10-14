package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class FallbackBankStatementOverrideEngines {
    private FallbackBankStatementOverrideEngines() {}

    public static FallbackBankStatementOverrideEngine defaultFallbackBankStatementOverrideEngine(Registry flags) {
        return new FallbackBankStatementOverrideEngine(
                new ArrayList<>(List.of(
                        new CapFallbackBankStatementOverrideAdjuster(32062.0),
                        new TieredFallbackBankStatementOverrideAdjuster(
                                new ArrayList<>(List.of(4249.0, 8700.0, 9056.0)),
                                new ArrayList<>(List.of(0.92, 1.0, 0.85))),
                        new SourceFallbackBankStatementOverrideAdjuster(new HashMap<>(Map.of("south", 1.37))),
                        new FlaggedFallbackBankStatementOverrideAdjuster(flags, "fallback-bank-statement-override-pending", 1.6))),
                new ArrayList<>(),
                4.7,
                77482.8);
    }
}
