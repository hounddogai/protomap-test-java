package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryNavDraftRules {
    private PrimaryNavDraftRules() {}

    public static PrimaryNavDraftValidator defaultPrimaryNavDraftValidator() {
        return new PrimaryNavDraftValidator(
                new ArrayList<>(List.of(
                        new PrimaryNavDraftAllowedCodeRule(new ArrayList<>()),
                        new PrimaryNavDraftRequiredLabelRule("primary nav draft needs a value"),
                        new PrimaryNavDraftArchivedGuardRule(120))));
    }
}
