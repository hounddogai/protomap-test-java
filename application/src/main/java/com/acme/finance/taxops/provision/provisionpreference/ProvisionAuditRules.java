package com.acme.finance.taxops.provision.provisionpreference;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionAuditRules {
    private ProvisionAuditRules() {}

    public static ProvisionAuditValidator defaultProvisionAuditValidator() {
        return new ProvisionAuditValidator(
                new ArrayList<>(List.of(
                        new ProvisionAuditRequiredOwnerIdRule("provision audit needs a value"),
                        new ProvisionAuditOwnerIdLengthRule(80),
                        new ProvisionAuditCodePrefixRule("OPS"),
                        new ProvisionAuditRequiredFiscalPeriodRule("provision audit needs an entry"))));
    }
}
