package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public final class ContractQuotaRules {
    private ContractQuotaRules() {}

    public static ContractQuotaValidator defaultContractQuotaValidator() {
        return new ContractQuotaValidator(
                new ArrayList<>(List.of(
                        new ContractQuotaRequiredCodeRule("contract quota needs a value"),
                        new ContractQuotaRatioRangeRule(9.6, 2874.3),
                        new ContractQuotaArchivedGuardRule(3600))));
    }
}
