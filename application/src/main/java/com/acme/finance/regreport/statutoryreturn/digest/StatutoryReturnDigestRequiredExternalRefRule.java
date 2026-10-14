package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnDigestRequiredExternalRefRule(String message) implements StatutoryReturnDigestRule {
    @Override
    public List<String> check(StatutoryReturnDigest item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
