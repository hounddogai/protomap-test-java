package com.acme.finance.regreport.statutoryreturn.digest;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnDigestRequiredLabelRule(String message) implements StatutoryReturnDigestRule {
    @Override
    public List<String> check(StatutoryReturnDigest item) {
        if ("".equals(item.getLabel().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
