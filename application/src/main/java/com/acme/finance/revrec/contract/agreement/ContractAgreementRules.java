package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;

public final class ContractAgreementRules {
    private ContractAgreementRules() {}

    public static ContractAgreementValidator defaultContractAgreementValidator() {
        return new ContractAgreementValidator(
                new ArrayList<>(List.of(
                        new ContractAgreementRequiredReviewerRule("contract agreement needs an entry"),
                        new ContractAgreementRequiredCodeRule("contract agreement needs an entry"),
                        new ContractAgreementCodeLengthRule(64),
                        new ContractAgreementRequiredNameRule("contract agreement needs a value"),
                        new ContractAgreementExpiresAtRangeRule(64, 1000))));
    }
}
