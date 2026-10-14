package com.acme.finance.cashmgmt.bankstatement.agreement;

import java.util.ArrayList;
import java.util.List;

public final class CappedBankStatementDigestRules {
    private CappedBankStatementDigestRules() {}

    public static CappedBankStatementDigestValidator defaultCappedBankStatementDigestValidator() {
        return new CappedBankStatementDigestValidator(
                new ArrayList<>(List.of(
                        new CappedBankStatementDigestWindowDaysRangeRule(1000, 3600),
                        new CappedBankStatementDigestRequiredCounterpartyRule("capped bank statement digest needs a value"),
                        new CappedBankStatementDigestContactEmailLengthRule(3600),
                        new CappedBankStatementDigestCodePrefixRule("X"),
                        new CappedBankStatementDigestExposureRangeRule(9.2, 327.0),
                        new CappedBankStatementDigestRequiredCodeRule("capped bank statement digest needs an entry"))));
    }
}
