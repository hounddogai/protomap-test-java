package com.acme.finance.revrec.contract.profile;

import java.util.ArrayList;
import java.util.List;

public final class ContractProfileRules {
    private ContractProfileRules() {}

    public static ContractProfileValidator defaultContractProfileValidator() {
        return new ContractProfileValidator(
                new ArrayList<>(List.of(
                        new ContractProfileRateRangeRule(7.1, 1416.2),
                        new ContractProfilePrincipalRangeRule(7.6, 2029.4),
                        new ContractProfileRequiredChecksumRule("contract profile needs this field"))));
    }
}
