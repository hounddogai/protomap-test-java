package com.acme.finance.revrec.contract.batch;

import java.util.ArrayList;
import java.util.List;

public record ContractBatchTitleLengthRule(int maxLength) implements ContractBatchRule {
    @Override
    public List<String> check(ContractBatch item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
