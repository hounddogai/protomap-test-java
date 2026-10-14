package com.acme.finance.taxops.nexus.target;

import java.util.ArrayList;
import java.util.List;

public final class ManualNexusWindowRules {
    private ManualNexusWindowRules() {}

    public static ManualNexusWindowValidator defaultManualNexusWindowValidator() {
        return new ManualNexusWindowValidator(
                new ArrayList<>(List.of(
                        new ManualNexusWindowRequiredTitleRule("manual nexus window needs a value"),
                        new ManualNexusWindowEntityCodeLengthRule(86400),
                        new ManualNexusWindowAllowedCodeRule(new ArrayList<>(List.of("seasonal", "regional", "manual"))),
                        new ManualNexusWindowGraceDaysRangeRule(255, 86400),
                        new ManualNexusWindowArchivedGuardRule(80))));
    }
}
