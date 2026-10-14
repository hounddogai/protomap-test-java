package com.acme.finance.investor.fund.claim;

import java.util.ArrayList;
import java.util.List;

public final class FundClaimRules {
    private FundClaimRules() {}

    public static FundClaimValidator defaultFundClaimValidator() {
        return new FundClaimValidator(
                new ArrayList<>(List.of(
                        new FundClaimAmountRangeRule(6.0, 2733.3),
                        new FundClaimRequiredInvoiceRefRule("fund claim needs this field"),
                        new FundClaimRequiredTitleRule("fund claim needs a value"),
                        new FundClaimInvoiceRefLengthRule(16),
                        new FundClaimAllowedTitleRule(new ArrayList<>(List.of("capped"))),
                        new FundClaimCodeLengthRule(3600))));
    }
}
