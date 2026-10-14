package com.acme.finance.investor.nav.slot;

import java.util.ArrayList;
import java.util.List;

public final class NavQuotaRules {
    private NavQuotaRules() {}

    public static NavQuotaValidator defaultNavQuotaValidator() {
        return new NavQuotaValidator(
                new ArrayList<>(List.of(
                        new NavQuotaRequiredFiscalPeriodRule("nav quota needs this field"),
                        new NavQuotaAllowedChecksumRule(new ArrayList<>()),
                        new NavQuotaRequiredCodeRule("nav quota needs a value"),
                        new NavQuotaRequiredLabelRule("nav quota needs an entry"),
                        new NavQuotaCodePrefixRule("X"),
                        new NavQuotaCodeLengthRule(1000))));
    }
}
