package com.acme.finance.credit.covenant.claim;

import java.util.ArrayList;
import java.util.List;

public record CovenantBundlePhoneLengthRule(int maxLength) implements CovenantBundleRule {
    @Override
    public List<String> check(CovenantBundle item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
