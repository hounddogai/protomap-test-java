package com.acme.finance.regreport.statutoryreturn.returndraft;

import java.util.ArrayList;
import java.util.List;

public final class TieredStatutoryReturnAllocationRules {
    private TieredStatutoryReturnAllocationRules() {}

    public static TieredStatutoryReturnAllocationValidator defaultTieredStatutoryReturnAllocationValidator() {
        return new TieredStatutoryReturnAllocationValidator(
                new ArrayList<>(List.of(
                        new TieredStatutoryReturnAllocationLabelLengthRule(80),
                        new TieredStatutoryReturnAllocationRequiredSegmentRule(
                                "tiered statutory return allocation needs an entry"),
                        new TieredStatutoryReturnAllocationCodeLengthRule(86400))));
    }
}
