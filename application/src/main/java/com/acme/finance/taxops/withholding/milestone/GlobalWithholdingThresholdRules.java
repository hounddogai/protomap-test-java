package com.acme.finance.taxops.withholding.milestone;

import java.util.ArrayList;
import java.util.List;

public final class GlobalWithholdingThresholdRules {
    private GlobalWithholdingThresholdRules() {}

    public static GlobalWithholdingThresholdValidator defaultGlobalWithholdingThresholdValidator() {
        return new GlobalWithholdingThresholdValidator(
                new ArrayList<>(List.of(
                        new GlobalWithholdingThresholdRequiredCodeRule("global withholding threshold needs a value"),
                        new GlobalWithholdingThresholdRequiredLedgerCodeRule("global withholding threshold needs an entry"),
                        new GlobalWithholdingThresholdCodePrefixRule("X"),
                        new GlobalWithholdingThresholdRequiredSourceRule("global withholding threshold needs an entry"))));
    }
}
