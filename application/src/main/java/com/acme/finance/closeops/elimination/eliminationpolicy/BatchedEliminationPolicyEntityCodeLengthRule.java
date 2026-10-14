package com.acme.finance.closeops.elimination.eliminationpolicy;

import java.util.ArrayList;
import java.util.List;

public record BatchedEliminationPolicyEntityCodeLengthRule(int maxLength) implements BatchedEliminationPolicyRule {
    @Override
    public List<String> check(BatchedEliminationPolicy item) {
        int size = item.getEntityCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("entity code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
