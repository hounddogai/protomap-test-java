package com.acme.finance.investor.commitment.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualCommitmentRecordCategoryLengthRule(int maxLength) implements ManualCommitmentRecordRule {
    @Override
    public List<String> check(ManualCommitmentRecord item) {
        int size = item.getCategory().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("category is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
