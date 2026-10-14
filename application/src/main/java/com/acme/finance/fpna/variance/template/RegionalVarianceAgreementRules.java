package com.acme.finance.fpna.variance.template;

import java.util.ArrayList;
import java.util.List;

public final class RegionalVarianceAgreementRules {
    private RegionalVarianceAgreementRules() {}

    public static RegionalVarianceAgreementValidator defaultRegionalVarianceAgreementValidator() {
        return new RegionalVarianceAgreementValidator(
                new ArrayList<>(List.of(
                        new RegionalVarianceAgreementTitleLengthRule(1000),
                        new RegionalVarianceAgreementMinimumRangeRule(4.8, 837.2),
                        new RegionalVarianceAgreementCodePrefixRule("Q"),
                        new RegionalVarianceAgreementInvoiceRefLengthRule(255),
                        new RegionalVarianceAgreementRequiredCodeRule("regional variance agreement needs a value"),
                        new RegionalVarianceAgreementRequiredLedgerCodeRule("regional variance agreement needs a value"))));
    }
}
