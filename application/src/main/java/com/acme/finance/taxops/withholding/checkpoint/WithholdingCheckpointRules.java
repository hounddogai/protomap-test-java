package com.acme.finance.taxops.withholding.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class WithholdingCheckpointRules {
    private WithholdingCheckpointRules() {}

    public static WithholdingCheckpointValidator defaultWithholdingCheckpointValidator() {
        return new WithholdingCheckpointValidator(
                new ArrayList<>(List.of(
                        new WithholdingCheckpointChannelLengthRule(255),
                        new WithholdingCheckpointRequiredChannelRule("withholding checkpoint needs a value"),
                        new WithholdingCheckpointArchivedGuardRule(3600),
                        new WithholdingCheckpointAllowedNameRule(new ArrayList<>(List.of("pending", "fallback", "rolling"))),
                        new WithholdingCheckpointCodePrefixRule("OPS"),
                        new WithholdingCheckpointRequiredNameRule("withholding checkpoint needs an entry"))));
    }
}
