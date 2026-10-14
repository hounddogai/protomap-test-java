package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;

public final class RollingContractAgreementRules {
    private RollingContractAgreementRules() {}

    public static RollingContractAgreementValidator defaultRollingContractAgreementValidator() {
        return new RollingContractAgreementValidator(
                new ArrayList<>(List.of(
                        new RollingContractAgreementCodeLengthRule(64),
                        new RollingContractAgreementLabelLengthRule(3600),
                        new RollingContractAgreementTitleLengthRule(1000),
                        new RollingContractAgreementDescriptionLengthRule(16))));
    }
}
