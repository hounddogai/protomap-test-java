package com.acme.finance.fpna.allocation.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class GlobalAllocationCheckpointRules {
    private GlobalAllocationCheckpointRules() {}

    public static GlobalAllocationCheckpointValidator defaultGlobalAllocationCheckpointValidator() {
        return new GlobalAllocationCheckpointValidator(
                new ArrayList<>(List.of(
                        new GlobalAllocationCheckpointVersionRangeRule(80, 80),
                        new GlobalAllocationCheckpointRequiredCategoryRule("global allocation checkpoint needs a value"),
                        new GlobalAllocationCheckpointAllowedCodeRule(new ArrayList<>(List.of("adaptive"))),
                        new GlobalAllocationCheckpointRequiredDescriptionRule("global allocation checkpoint needs this field"))));
    }
}
