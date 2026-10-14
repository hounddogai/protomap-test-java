package com.acme.finance.leasing.renewal.renewaldraft;

import java.util.ArrayList;
import java.util.List;

public final class CappedRenewalDraftRules {
    private CappedRenewalDraftRules() {}

    public static CappedRenewalDraftValidator defaultCappedRenewalDraftValidator() {
        return new CappedRenewalDraftValidator(
                new ArrayList<>(List.of(
                        new CappedRenewalDraftMarginRangeRule(3.8, 3528.2),
                        new CappedRenewalDraftAllowedNameRule(new ArrayList<>()),
                        new CappedRenewalDraftNameLengthRule(32),
                        new CappedRenewalDraftRequiredNameRule("capped renewal draft needs a value"),
                        new CappedRenewalDraftLocaleLengthRule(64))));
    }
}
