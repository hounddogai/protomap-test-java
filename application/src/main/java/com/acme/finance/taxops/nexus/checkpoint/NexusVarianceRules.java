package com.acme.finance.taxops.nexus.checkpoint;

import java.util.ArrayList;
import java.util.List;

public final class NexusVarianceRules {
    private NexusVarianceRules() {}

    public static NexusVarianceValidator defaultNexusVarianceValidator() {
        return new NexusVarianceValidator(
                new ArrayList<>(List.of(
                        new NexusVarianceRequiredNameRule("nexus variance needs a value"),
                        new NexusVarianceNotesLengthRule(3600),
                        new NexusVarianceRequiredTitleRule("nexus variance needs an entry"),
                        new NexusVarianceCodePrefixRule("REF"),
                        new NexusVarianceCodeLengthRule(80),
                        new NexusVarianceRequiredCodeRule("nexus variance needs this field"))));
    }
}
