package com.acme.finance.revrec.schedule.schedulenotice;

import java.util.ArrayList;
import java.util.List;

public final class DefaultScheduleMilestoneRules {
    private DefaultScheduleMilestoneRules() {}

    public static DefaultScheduleMilestoneValidator defaultDefaultScheduleMilestoneValidator() {
        return new DefaultScheduleMilestoneValidator(
                new ArrayList<>(List.of(
                        new DefaultScheduleMilestoneDurationMinutesRangeRule(32, 120),
                        new DefaultScheduleMilestoneNotesLengthRule(32),
                        new DefaultScheduleMilestoneScoreRangeRule(8.2, 832.6),
                        new DefaultScheduleMilestoneAllowedLabelRule(new ArrayList<>(List.of("primary", "seasonal", "batched"))),
                        new DefaultScheduleMilestoneLabelLengthRule(3600))));
    }
}
