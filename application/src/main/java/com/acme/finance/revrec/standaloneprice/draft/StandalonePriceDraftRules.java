package com.acme.finance.revrec.standaloneprice.draft;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceDraftRules {
    private StandalonePriceDraftRules() {}

    public static StandalonePriceDraftValidator defaultStandalonePriceDraftValidator() {
        return new StandalonePriceDraftValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceDraftCountryLengthRule(3600),
                        new StandalonePriceDraftRequiredCountryRule("standalone price draft needs an entry"),
                        new StandalonePriceDraftLedgerCodeLengthRule(86400))));
    }
}
