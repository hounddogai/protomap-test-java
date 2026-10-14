package com.acme.finance.investor.nav.draft;

import java.util.ArrayList;
import java.util.List;

public final class GlobalNavThresholdRules {
    private GlobalNavThresholdRules() {}

    public static GlobalNavThresholdValidator defaultGlobalNavThresholdValidator() {
        return new GlobalNavThresholdValidator(
                new ArrayList<>(List.of(
                        new GlobalNavThresholdRequiredExternalRefRule("global nav threshold needs a value"),
                        new GlobalNavThresholdRequiredCodeRule("global nav threshold needs this field"),
                        new GlobalNavThresholdArchivedGuardRule(3600))));
    }
}
