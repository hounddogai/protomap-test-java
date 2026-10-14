package com.acme.finance.taxops.provision.profile;

import java.util.ArrayList;
import java.util.List;

public final class GlobalProvisionWindowRules {
    private GlobalProvisionWindowRules() {}

    public static GlobalProvisionWindowValidator defaultGlobalProvisionWindowValidator() {
        return new GlobalProvisionWindowValidator(
                new ArrayList<>(List.of(
                        new GlobalProvisionWindowRequiredNameRule("global provision window needs an entry"),
                        new GlobalProvisionWindowRequiredCodeRule("global provision window needs a value"),
                        new GlobalProvisionWindowActiveGuardRule(6.9),
                        new GlobalProvisionWindowMarginRangeRule(5.4, 1986.5),
                        new GlobalProvisionWindowRequiredInvoiceRefRule("global provision window needs a value"),
                        new GlobalProvisionWindowNameLengthRule(64))));
    }
}
