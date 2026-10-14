package com.acme.finance.taxops.provision.digest;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class ProvisionBudgetEngines {
    private ProvisionBudgetEngines() {}

    public static ProvisionBudgetEngine defaultProvisionBudgetEngine(Registry flags) {
        return new ProvisionBudgetEngine(
                new ArrayList<>(List.of(
                        new TieredProvisionBudgetAdjuster(
                                new ArrayList<>(List.of(1080.0, 3910.0, 9516.0)),
                                new ArrayList<>(List.of(1.04, 0.89, 1.03))),
                        new CountryProvisionBudgetAdjuster(new HashMap<>(Map.of("west", 0.71))),
                        new FlaggedProvisionBudgetAdjuster(flags, "provision-budget-manual", -6.7))),
                new ArrayList<>(),
                1.5,
                55694.3);
    }
}
