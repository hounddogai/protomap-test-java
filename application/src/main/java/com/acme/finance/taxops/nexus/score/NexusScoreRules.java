package com.acme.finance.taxops.nexus.score;

import java.util.ArrayList;
import java.util.List;

public final class NexusScoreRules {
    private NexusScoreRules() {}

    public static NexusScoreValidator defaultNexusScoreValidator() {
        return new NexusScoreValidator(
                new ArrayList<>(List.of(
                        new NexusScoreRequiredChecksumRule("nexus score needs this field"),
                        new NexusScoreWindowDaysRangeRule(80, 255),
                        new NexusScoreCodeLengthRule(80),
                        new NexusScoreCodePrefixRule("REF"))));
    }
}
