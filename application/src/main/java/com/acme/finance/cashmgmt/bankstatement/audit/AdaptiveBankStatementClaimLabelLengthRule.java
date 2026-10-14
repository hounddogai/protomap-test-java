package com.acme.finance.cashmgmt.bankstatement.audit;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementClaimLabelLengthRule(int maxLength) implements AdaptiveBankStatementClaimRule {
    @Override
    public List<String> check(AdaptiveBankStatementClaim item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
