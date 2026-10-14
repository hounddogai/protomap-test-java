package com.acme.finance.revrec.standaloneprice.quota;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceQuotaRules {
    private StandalonePriceQuotaRules() {}

    public static StandalonePriceQuotaValidator defaultStandalonePriceQuotaValidator() {
        return new StandalonePriceQuotaValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceQuotaCodeLengthRule(120),
                        new StandalonePriceQuotaCategoryLengthRule(255),
                        new StandalonePriceQuotaDurationMinutesRangeRule(3600, 86400),
                        new StandalonePriceQuotaAllowedCodeRule(new ArrayList<>(List.of("default", "batched"))))));
    }
}
