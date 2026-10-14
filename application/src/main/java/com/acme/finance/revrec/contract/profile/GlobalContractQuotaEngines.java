package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class GlobalContractQuotaEngines {
    private GlobalContractQuotaEngines() {}

    public static GlobalContractQuotaEngine defaultGlobalContractQuotaEngine(Registry flags) {
        return new GlobalContractQuotaEngine(
                new ArrayList<>(List.of(
                        new FlaggedGlobalContractQuotaAdjuster(flags, "global-contract-quota-adaptive", 5.3),
                        new CapGlobalContractQuotaAdjuster(28470.0),
                        new RoundingGlobalContractQuotaAdjuster(0.25),
                        new PercentGlobalContractQuotaAdjuster(-6.5),
                        new CountryGlobalContractQuotaAdjuster(new HashMap<>(Map.of("retail", 1.07))))),
                new ArrayList<>(),
                1.2,
                79257.5);
    }
}
