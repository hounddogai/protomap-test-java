package com.acme.finance.credit.creditline.lineplan;

import java.util.ArrayList;
import java.util.List;

public final class CappedCreditLineOverrideRules {
    private CappedCreditLineOverrideRules() {}

    public static CappedCreditLineOverrideValidator defaultCappedCreditLineOverrideValidator() {
        return new CappedCreditLineOverrideValidator(
                new ArrayList<>(List.of(
                        new CappedCreditLineOverrideCodeLengthRule(80),
                        new CappedCreditLineOverrideApprovedGuardRule(120),
                        new CappedCreditLineOverrideLabelLengthRule(64),
                        new CappedCreditLineOverrideRequiredCodeRule("capped credit line override needs this field"),
                        new CappedCreditLineOverrideAllowedUnitRule(new ArrayList<>()),
                        new CappedCreditLineOverrideRequiredLabelRule("capped credit line override needs an entry"))));
    }
}
