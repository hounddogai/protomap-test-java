package com.acme.finance.investor.commitment.cycle;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryCommitmentScheduleRules {
    private PrimaryCommitmentScheduleRules() {}

    public static PrimaryCommitmentScheduleValidator defaultPrimaryCommitmentScheduleValidator() {
        return new PrimaryCommitmentScheduleValidator(
                new ArrayList<>(List.of(
                        new PrimaryCommitmentScheduleFloorValueRangeRule(7.0, 922.2),
                        new PrimaryCommitmentScheduleCodeLengthRule(255),
                        new PrimaryCommitmentScheduleLabelLengthRule(1000),
                        new PrimaryCommitmentScheduleRequiredLabelRule("primary commitment schedule needs a value"),
                        new PrimaryCommitmentScheduleExternalRefLengthRule(80),
                        new PrimaryCommitmentSchedulePhoneLengthRule(3600))));
    }
}
