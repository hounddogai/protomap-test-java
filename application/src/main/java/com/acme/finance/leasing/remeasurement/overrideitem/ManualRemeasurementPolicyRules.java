package com.acme.finance.leasing.remeasurement.overrideitem;

import java.util.ArrayList;
import java.util.List;

public final class ManualRemeasurementPolicyRules {
    private ManualRemeasurementPolicyRules() {}

    public static ManualRemeasurementPolicyValidator defaultManualRemeasurementPolicyValidator() {
        return new ManualRemeasurementPolicyValidator(
                new ArrayList<>(List.of(
                        new ManualRemeasurementPolicyRequiredLabelRule("manual remeasurement policy needs this field"),
                        new ManualRemeasurementPolicySequenceRangeRule(32, 80),
                        new ManualRemeasurementPolicyRequiredCodeRule("manual remeasurement policy needs this field"),
                        new ManualRemeasurementPolicyRequiredLedgerCodeRule("manual remeasurement policy needs an entry"))));
    }
}
