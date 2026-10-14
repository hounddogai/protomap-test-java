package com.acme.finance.closeops.accrual.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class AccrualAgreementEngines {
    private AccrualAgreementEngines() {}

    public static AccrualAgreementEngine defaultAccrualAgreementEngine(Registry flags) {
        return new AccrualAgreementEngine(
                new ArrayList<>(List.of(
                        new FlaggedAccrualAgreementAdjuster(flags, "accrual-agreement-tiered", 8.8),
                        new RoundingAccrualAgreementAdjuster(0.05),
                        new NameAccrualAgreementAdjuster(new HashMap<>(Map.of("north", 1.21))))),
                new ArrayList<>(),
                4.2,
                46687.0);
    }
}
