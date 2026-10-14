package com.acme.finance.revrec.standaloneprice.ledger;

import java.util.ArrayList;
import java.util.List;

public final class StandalonePriceLedgerRules {
    private StandalonePriceLedgerRules() {}

    public static StandalonePriceLedgerValidator defaultStandalonePriceLedgerValidator() {
        return new StandalonePriceLedgerValidator(
                new ArrayList<>(List.of(
                        new StandalonePriceLedgerNameLengthRule(16),
                        new StandalonePriceLedgerCapacityRangeRule(64, 80),
                        new StandalonePriceLedgerRequiredExternalRefRule("standalone price ledger needs a value"))));
    }
}
