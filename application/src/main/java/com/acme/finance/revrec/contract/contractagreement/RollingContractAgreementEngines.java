package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class RollingContractAgreementEngines {
    private RollingContractAgreementEngines() {}

    public static RollingContractAgreementEngine defaultRollingContractAgreementEngine() {
        return new RollingContractAgreementEngine(
                new ArrayList<>(List.of(
                        new PercentRollingContractAgreementAdjuster(-7.5),
                        new CapRollingContractAgreementAdjuster(9214.0),
                        new SegmentRollingContractAgreementAdjuster(
                                new HashMap<>(Map.of("north", 1.36, "online", 1.04, "west", 1.4))))),
                new ArrayList<>(),
                5.0,
                70798.4);
    }
}
