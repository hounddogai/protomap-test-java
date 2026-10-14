package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public final class GlobalFundSlotRules {
    private GlobalFundSlotRules() {}

    public static GlobalFundSlotValidator defaultGlobalFundSlotValidator() {
        return new GlobalFundSlotValidator(
                new ArrayList<>(List.of(
                        new GlobalFundSlotRequiredNotesRule("global fund slot needs a value"),
                        new GlobalFundSlotCodeLengthRule(255),
                        new GlobalFundSlotCodePrefixRule("ACM"),
                        new GlobalFundSlotRegionLengthRule(32))));
    }
}
