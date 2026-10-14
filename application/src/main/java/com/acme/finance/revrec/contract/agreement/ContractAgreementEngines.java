package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.flags.Registry;
import java.util.ArrayList;
import java.util.List;

public final class ContractAgreementEngines {
    private ContractAgreementEngines() {}

    public static ContractAgreementEngine defaultContractAgreementEngine(Registry flags) {
        return new ContractAgreementEngine(
                new ArrayList<>(List.of(
                        new CapContractAgreementAdjuster(33173.0),
                        new MinimumContractAgreementAdjuster(3.1),
                        new FlaggedContractAgreementAdjuster(flags, "contract-agreement-adaptive", 0.9))),
                new ArrayList<>(),
                2.8,
                6510.2);
    }
}
