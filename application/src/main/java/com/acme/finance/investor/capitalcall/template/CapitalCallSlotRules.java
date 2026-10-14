package com.acme.finance.investor.capitalcall.template;

import java.util.ArrayList;
import java.util.List;

public final class CapitalCallSlotRules {
    private CapitalCallSlotRules() {}

    public static CapitalCallSlotValidator defaultCapitalCallSlotValidator() {
        return new CapitalCallSlotValidator(
                new ArrayList<>(List.of(
                        new CapitalCallSlotCodeLengthRule(32),
                        new CapitalCallSlotRequiredLedgerCodeRule("capital call slot needs this field"),
                        new CapitalCallSlotTitleLengthRule(255))));
    }
}
