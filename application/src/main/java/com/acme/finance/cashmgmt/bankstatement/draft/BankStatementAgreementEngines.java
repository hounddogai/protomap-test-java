package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class BankStatementAgreementEngines {
    private BankStatementAgreementEngines() {}

    public static BankStatementAgreementEngine defaultBankStatementAgreementEngine(Registry flags) {
        return new BankStatementAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentBankStatementAgreementAdjuster(-4.2),
                        new FlaggedBankStatementAgreementAdjuster(flags, "bank-statement-agreement-lenient", -8.7),
                        new RoundingBankStatementAgreementAdjuster(1.0),
                        new CategoryBankStatementAgreementAdjuster(
                                new HashMap<>(Map.of("central", 0.86, "online", 0.8, "retail", 1.25))),
                        new BankStatementAgreementGraceDaysOffsetAdjuster(1.29))),
                new ArrayList<>(),
                4.5,
                61820.1);
    }
}
