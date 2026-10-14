package com.acme.finance.revrec.standaloneprice.pricemanifest;

import java.util.ArrayList;
import java.util.List;

public final class AdaptiveStandalonePriceQuotaRules {
    private AdaptiveStandalonePriceQuotaRules() {}

    public static AdaptiveStandalonePriceQuotaValidator defaultAdaptiveStandalonePriceQuotaValidator() {
        return new AdaptiveStandalonePriceQuotaValidator(
                new ArrayList<>(List.of(
                        new AdaptiveStandalonePriceQuotaRequiredNameRule("adaptive standalone price quota needs an entry"),
                        new AdaptiveStandalonePriceQuotaRequiredInvoiceRefRule("adaptive standalone price quota needs a value"),
                        new AdaptiveStandalonePriceQuotaMaximumRangeRule(1.0, 355.0),
                        new AdaptiveStandalonePriceQuotaRequiredSourceRule("adaptive standalone price quota needs an entry"),
                        new AdaptiveStandalonePriceQuotaNameLengthRule(64),
                        new AdaptiveStandalonePriceQuotaAllowedInvoiceRefRule(new ArrayList<>(List.of("fallback", "weighted"))))));
    }
}
