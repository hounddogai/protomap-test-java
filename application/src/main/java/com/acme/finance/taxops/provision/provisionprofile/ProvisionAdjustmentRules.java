package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public final class ProvisionAdjustmentRules {
    private ProvisionAdjustmentRules() {}

    public static ProvisionAdjustmentValidator defaultProvisionAdjustmentValidator() {
        return new ProvisionAdjustmentValidator(
                new ArrayList<>(List.of(
                        new ProvisionAdjustmentBookingDateRangeRule(120, 86400),
                        new ProvisionAdjustmentNameLengthRule(32),
                        new ProvisionAdjustmentPhoneLengthRule(86400))));
    }
}
