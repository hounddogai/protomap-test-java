package com.acme.finance.taxops.nexus.template;

import java.util.ArrayList;
import java.util.List;

public final class CappedNexusProfileRules {
    private CappedNexusProfileRules() {}

    public static CappedNexusProfileValidator defaultCappedNexusProfileValidator() {
        return new CappedNexusProfileValidator(
                new ArrayList<>(List.of(
                        new CappedNexusProfileCodeLengthRule(3600),
                        new CappedNexusProfileAllowedUnitRule(new ArrayList<>(List.of("fallback", "tiered"))),
                        new CappedNexusProfileCodePrefixRule("Q"),
                        new CappedNexusProfileRequiredNameRule("capped nexus profile needs this field"),
                        new CappedNexusProfileRequiredCodeRule("capped nexus profile needs a value"),
                        new CappedNexusProfileVisibleGuardRule(16))));
    }
}
