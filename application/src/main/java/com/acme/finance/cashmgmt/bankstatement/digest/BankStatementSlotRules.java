package com.acme.finance.cashmgmt.bankstatement.digest;

import java.util.ArrayList;
import java.util.List;

public final class BankStatementSlotRules {
    private BankStatementSlotRules() {}

    public static BankStatementSlotValidator defaultBankStatementSlotValidator() {
        return new BankStatementSlotValidator(
                new ArrayList<>(List.of(
                        new BankStatementSlotCodeLengthRule(86400),
                        new BankStatementSlotRequiredTitleRule("bank statement slot needs a value"),
                        new BankStatementSlotRequiredCodeRule("bank statement slot needs an entry"),
                        new BankStatementSlotGraceDaysRangeRule(120, 255))));
    }
}
