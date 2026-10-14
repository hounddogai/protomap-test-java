package com.acme.finance.revrec.standaloneprice.request;

import java.util.ArrayList;
import java.util.List;

public final class PrimaryStandalonePriceRequestRules {
    private PrimaryStandalonePriceRequestRules() {}

    public static PrimaryStandalonePriceRequestValidator defaultPrimaryStandalonePriceRequestValidator() {
        return new PrimaryStandalonePriceRequestValidator(
                new ArrayList<>(List.of(
                        new PrimaryStandalonePriceRequestGraceDaysRangeRule(16, 32),
                        new PrimaryStandalonePriceRequestCodeLengthRule(64),
                        new PrimaryStandalonePriceRequestCodePrefixRule("Q"),
                        new PrimaryStandalonePriceRequestRegionLengthRule(1000),
                        new PrimaryStandalonePriceRequestRequiredRegionRule("primary standalone price request needs an entry"),
                        new PrimaryStandalonePriceRequestTitleLengthRule(86400))));
    }
}
