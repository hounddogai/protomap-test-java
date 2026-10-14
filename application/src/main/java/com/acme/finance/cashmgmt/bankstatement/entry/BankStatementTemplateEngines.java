package com.acme.finance.cashmgmt.bankstatement.entry;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class BankStatementTemplateEngines {
    private BankStatementTemplateEngines() {}

    public static BankStatementTemplateEngine defaultBankStatementTemplateEngine(Registry flags) {
        return new BankStatementTemplateEngine(
                new ArrayList<>(List.of(
                        new BankStatementTemplateCostOffsetAdjuster(1.22),
                        new MinimumBankStatementTemplateAdjuster(31.2),
                        new CapBankStatementTemplateAdjuster(8216.0),
                        new FlaggedBankStatementTemplateAdjuster(flags, "bank-statement-template-primary", -5.4),
                        new TieredBankStatementTemplateAdjuster(
                                new ArrayList<>(List.of(4824.0, 5333.0, 6972.0, 8069.0)),
                                new ArrayList<>(List.of(1.09, 0.93, 1.11, 0.9))))),
                new ArrayList<>(),
                1.1,
                94842.7);
    }
}
