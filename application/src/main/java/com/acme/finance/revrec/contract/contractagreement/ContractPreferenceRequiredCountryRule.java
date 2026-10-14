package com.acme.finance.revrec.contract.contractagreement;

import java.util.ArrayList;
import java.util.List;

public record ContractPreferenceRequiredCountryRule(String message) implements ContractPreferenceRule {
    @Override
    public List<String> check(ContractPreference item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
