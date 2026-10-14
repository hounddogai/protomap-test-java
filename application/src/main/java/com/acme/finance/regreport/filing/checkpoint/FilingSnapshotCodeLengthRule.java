package com.acme.finance.regreport.filing.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record FilingSnapshotCodeLengthRule(int maxLength) implements FilingSnapshotRule {
    @Override
    public List<String> check(FilingSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
