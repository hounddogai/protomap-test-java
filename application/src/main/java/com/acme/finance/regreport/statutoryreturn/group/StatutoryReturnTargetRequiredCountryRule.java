package com.acme.finance.regreport.statutoryreturn.group;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnTargetRequiredCountryRule(String message) implements StatutoryReturnTargetRule {
    @Override
    public List<String> check(StatutoryReturnTarget item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
