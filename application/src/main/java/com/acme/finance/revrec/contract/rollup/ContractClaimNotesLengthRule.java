package com.acme.finance.revrec.contract.rollup;

import java.util.ArrayList;
import java.util.List;

public record ContractClaimNotesLengthRule(int maxLength) implements ContractClaimRule {
    @Override
    public List<String> check(ContractClaim item) {
        int size = item.getNotes().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("notes is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
