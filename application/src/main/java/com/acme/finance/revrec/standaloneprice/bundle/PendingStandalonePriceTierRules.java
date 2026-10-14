package com.acme.finance.revrec.standaloneprice.bundle;

import java.util.ArrayList;
import java.util.List;

public final class PendingStandalonePriceTierRules {
    private PendingStandalonePriceTierRules() {}

    public static PendingStandalonePriceTierValidator defaultPendingStandalonePriceTierValidator() {
        return new PendingStandalonePriceTierValidator(
                new ArrayList<>(List.of(
                        new PendingStandalonePriceTierAllowedCodeRule(
                                new ArrayList<>(List.of("pending", "default", "regional"))),
                        new PendingStandalonePriceTierCodePrefixRule("Q"),
                        new PendingStandalonePriceTierRequiredCategoryRule("pending standalone price tier needs a value"))));
    }
}
