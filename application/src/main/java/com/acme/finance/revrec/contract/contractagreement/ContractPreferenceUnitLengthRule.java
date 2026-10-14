package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;

public record ContractPreferenceUnitLengthRule(int maxLength) implements ContractPreferenceRule {
    @Override
    public List<String> check(ContractPreference item) {
        int size = item.getUnit().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("unit is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
