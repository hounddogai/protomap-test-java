package com.acme.finance.cashmgmt.bankstatement.batch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class LenientBankStatementTemplateEngines {
    private LenientBankStatementTemplateEngines() {}

    public static LenientBankStatementTemplateEngine defaultLenientBankStatementTemplateEngine() {
        return new LenientBankStatementTemplateEngine(
                new ArrayList<>(List.of(
                        new PercentLenientBankStatementTemplateAdjuster(-0.0),
                        new TieredLenientBankStatementTemplateAdjuster(
                                new ArrayList<>(List.of(1900.0, 3578.0, 7453.0)),
                                new ArrayList<>(List.of(0.94, 1.18, 0.85))),
                        new CategoryLenientBankStatementTemplateAdjuster(
                                new HashMap<>(Map.of("online", 1.34, "south", 1.38, "north", 1.05))),
                        new MinimumLenientBankStatementTemplateAdjuster(43.6))),
                new ArrayList<>(),
                1.7,
                50475.8);
    }
}
