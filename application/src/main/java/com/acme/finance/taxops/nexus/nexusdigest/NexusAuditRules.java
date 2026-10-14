package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public final class NexusAuditRules {
    private NexusAuditRules() {}

    public static NexusAuditValidator defaultNexusAuditValidator() {
        return new NexusAuditValidator(
                new ArrayList<>(List.of(
                        new NexusAuditLabelLengthRule(255),
                        new NexusAuditRequiredSourceRule("nexus audit needs a value"),
                        new NexusAuditAllowedLabelRule(new ArrayList<>(List.of("default", "strict"))),
                        new NexusAuditRequiredCodeRule("nexus audit needs this field"),
                        new NexusAuditCodePrefixRule("X"))));
    }
}
