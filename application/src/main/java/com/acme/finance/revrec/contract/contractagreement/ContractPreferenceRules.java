package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;

public final class ContractPreferenceRules {
    private ContractPreferenceRules() {}

    public static ContractPreferenceValidator defaultContractPreferenceValidator() {
        return new ContractPreferenceValidator(
                new ArrayList<>(List.of(
                        new ContractPreferenceCodeLengthRule(120),
                        new ContractPreferenceRequiredCountryRule("contract preference needs an entry"),
                        new ContractPreferenceUnitLengthRule(120))));
    }
}
