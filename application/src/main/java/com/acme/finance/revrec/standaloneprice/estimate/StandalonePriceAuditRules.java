package com.acme.finance.revrec.standaloneprice.estimate;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceAuditRules {
    private StandalonePriceAuditRules() {}

    public static StandalonePriceAuditValidator defaultStandalonePriceAuditValidator() {
        return new StandalonePriceAuditValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceAuditQuantityRangeRule(16, 64),
                        new StandalonePriceAuditVersionRangeRule(80, 3600),
                        new StandalonePriceAuditRequiredCodeRule("standalone price audit needs this field"),
                        new StandalonePriceAuditTitleLengthRule(80),
                        new StandalonePriceAuditRequiredTitleRule("standalone price audit needs an entry"))));
    }
}
