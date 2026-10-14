package com.acme.finance.taxops.nexus.budget;

import java.util.ArrayList;
import java.util.List;

public final class NexusQuotaRules {
    private NexusQuotaRules() {}

    public static NexusQuotaValidator defaultNexusQuotaValidator() {
        return new NexusQuotaValidator(
                new ArrayList<>(List.of(
                        new NexusQuotaCodeLengthRule(16),
                        new NexusQuotaRequiredNameRule("nexus quota needs a value"),
                        new NexusQuotaEntityCodeLengthRule(64),
                        new NexusQuotaRequiredCodeRule("nexus quota needs an entry"))));
    }
}
