package com.acme.finance.taxops.nexus.metric;

import java.util.ArrayList;
import java.util.List;

public final class PendingNexusQuotaRules {
    private PendingNexusQuotaRules() {}

    public static PendingNexusQuotaValidator defaultPendingNexusQuotaValidator() {
        return new PendingNexusQuotaValidator(
                new ArrayList<>(List.of(
                        new PendingNexusQuotaPinnedGuardRule(4.5),
                        new PendingNexusQuotaCodeLengthRule(255),
                        new PendingNexusQuotaRequiredOwnerIdRule("pending nexus quota needs an entry"),
                        new PendingNexusQuotaOwnerIdLengthRule(16),
                        new PendingNexusQuotaVersionRangeRule(1000, 86400),
                        new PendingNexusQuotaAllowedCodeRule(new ArrayList<>()))));
    }
}
