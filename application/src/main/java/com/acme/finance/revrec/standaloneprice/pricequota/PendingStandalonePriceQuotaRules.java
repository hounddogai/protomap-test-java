package com.acme.finance.revrec.standaloneprice.pricequota;

import java.util.ArrayList;
import java.util.List;

public final class PendingStandalonePriceQuotaRules {
    private PendingStandalonePriceQuotaRules() {}

    public static PendingStandalonePriceQuotaValidator defaultPendingStandalonePriceQuotaValidator() {
        return new PendingStandalonePriceQuotaValidator(
                new ArrayList<>(List.of(
                        new PendingStandalonePriceQuotaRequiredLabelRule("pending standalone price quota needs a value"),
                        new PendingStandalonePriceQuotaRequiredCodeRule("pending standalone price quota needs an entry"),
                        new PendingStandalonePriceQuotaApprovedGuardRule(1.6))));
    }
}
