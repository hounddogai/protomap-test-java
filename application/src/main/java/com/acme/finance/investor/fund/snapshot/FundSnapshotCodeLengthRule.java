package com.acme.finance.investor.fund.snapshot;

import java.util.ArrayList;
import java.util.List;

public record FundSnapshotCodeLengthRule(int maxLength) implements FundSnapshotRule {
    @Override
    public List<String> check(FundSnapshot item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
