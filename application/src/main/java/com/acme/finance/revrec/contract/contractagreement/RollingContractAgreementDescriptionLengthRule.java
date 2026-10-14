package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;

public record RollingContractAgreementDescriptionLengthRule(int maxLength) implements RollingContractAgreementRule {
    @Override
    public List<String> check(RollingContractAgreement item) {
        int size = item.getDescription().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("description is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
