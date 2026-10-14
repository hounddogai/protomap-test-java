package com.acme.finance.investor.fund.agreement;

import java.util.ArrayList;
import java.util.List;

public final class FundAgreementRules {
    private FundAgreementRules() {}

    public static FundAgreementValidator defaultFundAgreementValidator() {
        return new FundAgreementValidator(
                new ArrayList<>(List.of(
                        new FundAgreementSequenceRangeRule(16, 16),
                        new FundAgreementCodeLengthRule(32),
                        new FundAgreementTitleLengthRule(86400),
                        new FundAgreementInterestRateRangeRule(9.7, 234.0))));
    }
}
