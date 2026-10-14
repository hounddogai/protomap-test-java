package com.acme.finance.investor.fund.assignment;

import java.util.ArrayList;
import java.util.List;

public final class FundSlotRules {
    private FundSlotRules() {}

    public static FundSlotValidator defaultFundSlotValidator() {
        return new FundSlotValidator(
                new ArrayList<>(List.of(
                        new FundSlotCodeLengthRule(1000),
                        new FundSlotCurrencyLengthRule(3600),
                        new FundSlotCodePrefixRule("REF"),
                        new FundSlotNameLengthRule(64))));
    }
}
