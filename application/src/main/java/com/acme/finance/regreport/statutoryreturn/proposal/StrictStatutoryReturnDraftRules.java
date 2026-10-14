package com.acme.finance.regreport.statutoryreturn.proposal;

import java.util.ArrayList;
import java.util.List;

public final class StrictStatutoryReturnDraftRules {
    private StrictStatutoryReturnDraftRules() {}

    public static StrictStatutoryReturnDraftValidator defaultStrictStatutoryReturnDraftValidator() {
        return new StrictStatutoryReturnDraftValidator(
                new ArrayList<>(List.of(
                        new StrictStatutoryReturnDraftNameLengthRule(120),
                        new StrictStatutoryReturnDraftCreatedAtRangeRule(255, 255),
                        new StrictStatutoryReturnDraftRequiredCountryRule("strict statutory return draft needs a value"),
                        new StrictStatutoryReturnDraftRequiredFiscalPeriodRule("strict statutory return draft needs this field"),
                        new StrictStatutoryReturnDraftVisibleGuardRule(3.7),
                        new StrictStatutoryReturnDraftApprovalLimitRangeRule(1.1, 2468.7))));
    }
}
