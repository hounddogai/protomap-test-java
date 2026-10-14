package com.acme.finance.investor.fund.summary;

import java.util.ArrayList;
import java.util.List;

public final class FundWindowRules {
    private FundWindowRules() {}

    public static FundWindowValidator defaultFundWindowValidator() {
        return new FundWindowValidator(
                new ArrayList<>(List.of(
                        new FundWindowActiveGuardRule(64),
                        new FundWindowLabelLengthRule(3600),
                        new FundWindowCodePrefixRule("X"),
                        new FundWindowInvoiceRefLengthRule(32),
                        new FundWindowRequiredInvoiceRefRule("fund window needs this field"))));
    }
}
