package com.acme.finance.taxops.filing.manifest;

import java.util.ArrayList;
import java.util.List;

public final class FilingTargetRules {
    private FilingTargetRules() {}

    public static FilingTargetValidator defaultFilingTargetValidator() {
        return new FilingTargetValidator(
                new ArrayList<>(List.of(
                        new FilingTargetCapacityRangeRule(16, 255),
                        new FilingTargetRequiredInvoiceRefRule("filing target needs an entry"),
                        new FilingTargetNameLengthRule(16),
                        new FilingTargetCodePrefixRule("ACM"),
                        new FilingTargetExpiresAtRangeRule(80, 3600))));
    }
}
