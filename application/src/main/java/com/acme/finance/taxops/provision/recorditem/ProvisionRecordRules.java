package com.acme.finance.taxops.provision.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionRecordRules {
    private ProvisionRecordRules() {}

    public static ProvisionRecordValidator defaultProvisionRecordValidator() {
        return new ProvisionRecordValidator(
                new ArrayList<>(List.of(
                        new ProvisionRecordCodeLengthRule(86400),
                        new ProvisionRecordRetriesRangeRule(86400, 86400),
                        new ProvisionRecordDiscountRangeRule(3.8, 1540.5),
                        new ProvisionRecordNameLengthRule(1000),
                        new ProvisionRecordRequiredNameRule("provision record needs a value"),
                        new ProvisionRecordCeilingRangeRule(4.9, 3199.0))));
    }
}
