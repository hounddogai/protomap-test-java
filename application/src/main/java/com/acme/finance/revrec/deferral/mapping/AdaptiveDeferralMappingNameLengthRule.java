package com.acme.finance.revrec.deferral.mapping;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveDeferralMappingNameLengthRule(int maxLength) implements AdaptiveDeferralMappingRule {
    @Override
    public List<String> check(AdaptiveDeferralMapping item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
