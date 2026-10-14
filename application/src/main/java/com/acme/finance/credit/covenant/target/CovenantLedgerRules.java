package com.acme.finance.credit.covenant.target;

import java.util.ArrayList;
import java.util.List;

public final class CovenantLedgerRules {
    private CovenantLedgerRules() {}

    public static CovenantLedgerValidator defaultCovenantLedgerValidator() {
        return new CovenantLedgerValidator(
                new ArrayList<>(List.of(
                        new CovenantLedgerExternalRefLengthRule(32),
                        new CovenantLedgerValueDateRangeRule(3600, 86400),
                        new CovenantLedgerApprovalLimitRangeRule(4.7, 4766.2),
                        new CovenantLedgerCodePrefixRule("REF"),
                        new CovenantLedgerRequiredNameRule("covenant ledger needs a value"),
                        new CovenantLedgerMinimumRangeRule(3.0, 1362.7))));
    }
}
