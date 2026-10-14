package com.acme.finance.leasing.rightofuse.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class RightOfUseCheckpointRules {
    private RightOfUseCheckpointRules() {}

    public static RightOfUseCheckpointValidator defaultRightOfUseCheckpointValidator() {
        return new RightOfUseCheckpointValidator(
                new ArrayList<>(List.of(
                        new RightOfUseCheckpointDescriptionLengthRule(80),
                        new RightOfUseCheckpointRequiredLabelRule("right of use checkpoint needs a value"),
                        new RightOfUseCheckpointActiveGuardRule(1.7),
                        new RightOfUseCheckpointTagsLimitRule(120, new ArrayList<>(List.of("manual", "global"))),
                        new RightOfUseCheckpointLabelLengthRule(86400))));
    }
}
