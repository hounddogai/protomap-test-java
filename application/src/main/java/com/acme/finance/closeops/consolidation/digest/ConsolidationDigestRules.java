package com.acme.finance.closeops.consolidation.digest;

import java.util.ArrayList;
import java.util.List;

public final class ConsolidationDigestRules {
    private ConsolidationDigestRules() {}

    public static ConsolidationDigestValidator defaultConsolidationDigestValidator() {
        return new ConsolidationDigestValidator(
                new ArrayList<>(List.of(
                        new ConsolidationDigestTitleLengthRule(80),
                        new ConsolidationDigestCodeLengthRule(120),
                        new ConsolidationDigestCodePrefixRule("ACM"))));
    }
}
