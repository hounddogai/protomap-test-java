package com.acme.finance.revrec.contract.agreement;

import java.util.ArrayList;
import java.util.List;

public record ContractAgreementRequiredNameRule(String message) implements ContractAgreementRule {
    @Override
    public List<String> check(ContractAgreement item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
