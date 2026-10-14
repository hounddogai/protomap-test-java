package com.acme.finance.taxops.nexus.nexusdigest;

import java.util.ArrayList;
import java.util.List;

public final class CappedNexusWindowRules {
    private CappedNexusWindowRules() {}

    public static CappedNexusWindowValidator defaultCappedNexusWindowValidator() {
        return new CappedNexusWindowValidator(
                new ArrayList<>(List.of(
                        new CappedNexusWindowNameLengthRule(120),
                        new CappedNexusWindowRegionLengthRule(120),
                        new CappedNexusWindowRequiredCodeRule("capped nexus window needs a value"),
                        new CappedNexusWindowCodePrefixRule("REF"),
                        new CappedNexusWindowPriorityRangeRule(80, 86400),
                        new CappedNexusWindowPhoneLengthRule(86400))));
    }
}
