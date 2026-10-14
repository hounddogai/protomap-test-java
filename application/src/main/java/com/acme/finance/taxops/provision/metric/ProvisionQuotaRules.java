package com.acme.finance.taxops.provision.metric;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionQuotaRules {
    private ProvisionQuotaRules() {}

    public static ProvisionQuotaValidator defaultProvisionQuotaValidator() {
        return new ProvisionQuotaValidator(
                new ArrayList<>(List.of(
                        new ProvisionQuotaTimezoneLengthRule(32),
                        new ProvisionQuotaRequiredTimezoneRule("provision quota needs a value"),
                        new ProvisionQuotaQuantityRangeRule(3600, 3600),
                        new ProvisionQuotaNotesLengthRule(32),
                        new ProvisionQuotaCodeLengthRule(255),
                        new ProvisionQuotaCodePrefixRule("REF"))));
    }
}
