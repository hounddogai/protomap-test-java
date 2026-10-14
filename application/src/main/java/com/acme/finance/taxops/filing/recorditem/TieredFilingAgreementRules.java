package com.acme.finance.taxops.filing.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class TieredFilingAgreementRules {
    private TieredFilingAgreementRules() {}

    public static TieredFilingAgreementValidator defaultTieredFilingAgreementValidator() {
        return new TieredFilingAgreementValidator(
                new ArrayList<>(List.of(
                        new TieredFilingAgreementRequiredCodeRule("tiered filing agreement needs an entry"),
                        new TieredFilingAgreementValueDateRangeRule(80, 86400),
                        new TieredFilingAgreementInvoiceRefLengthRule(32))));
    }
}
