package com.acme.finance.taxops.provision.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionMappingRules {
    private ProvisionMappingRules() {}

    public static ProvisionMappingValidator defaultProvisionMappingValidator() {
        return new ProvisionMappingValidator(
                new ArrayList<>(List.of(
                        new ProvisionMappingMarginRangeRule(2.4, 1836.3),
                        new ProvisionMappingNameLengthRule(64),
                        new ProvisionMappingChecksumLengthRule(1000),
                        new ProvisionMappingCodeLengthRule(120),
                        new ProvisionMappingRequiredCodeRule("provision mapping needs this field"),
                        new ProvisionMappingPrincipalRangeRule(7.1, 1899.0))));
    }
}
