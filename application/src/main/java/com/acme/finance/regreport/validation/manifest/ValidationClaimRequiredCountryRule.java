package com.acme.finance.regreport.validation.manifest;

import java.util.ArrayList;
import java.util.List;

public record ValidationClaimRequiredCountryRule(String message) implements ValidationClaimRule {
    @Override
    public List<String> check(ValidationClaim item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
