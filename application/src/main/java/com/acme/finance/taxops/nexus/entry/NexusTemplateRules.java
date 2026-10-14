package com.acme.finance.taxops.nexus.entry;

import java.util.ArrayList;
import java.util.List;

public final class NexusTemplateRules {
    private NexusTemplateRules() {}

    public static NexusTemplateValidator defaultNexusTemplateValidator() {
        return new NexusTemplateValidator(
                new ArrayList<>(List.of(
                        new NexusTemplateRetriesRangeRule(16, 1000),
                        new NexusTemplateNameLengthRule(80),
                        new NexusTemplateRequiredExternalRefRule("nexus template needs this field"),
                        new NexusTemplateAllowedExternalRefRule(new ArrayList<>(List.of("seasonal"))),
                        new NexusTemplateExternalRefLengthRule(86400))));
    }
}
