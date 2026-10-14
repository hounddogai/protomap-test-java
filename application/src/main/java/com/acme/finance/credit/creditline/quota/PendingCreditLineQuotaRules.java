package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public final class PendingCreditLineQuotaRules {
    private PendingCreditLineQuotaRules() {}

    public static PendingCreditLineQuotaValidator defaultPendingCreditLineQuotaValidator() {
        return new PendingCreditLineQuotaValidator(
                new ArrayList<>(List.of(
                        new PendingCreditLineQuotaRequiredRegionRule("pending credit line quota needs a value"),
                        new PendingCreditLineQuotaAllowedTimezoneRule(new ArrayList<>(List.of("global"))),
                        new PendingCreditLineQuotaRequiredCodeRule("pending credit line quota needs an entry"))));
    }
}
