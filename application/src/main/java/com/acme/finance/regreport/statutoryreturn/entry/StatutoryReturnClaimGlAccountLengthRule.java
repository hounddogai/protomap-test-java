package com.acme.finance.regreport.statutoryreturn.entry;

import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnClaimGlAccountLengthRule(int maxLength) implements StatutoryReturnClaimRule {
    @Override
    public List<String> check(StatutoryReturnClaim item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
