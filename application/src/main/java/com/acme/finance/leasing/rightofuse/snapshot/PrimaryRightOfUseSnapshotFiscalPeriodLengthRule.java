package com.acme.finance.leasing.rightofuse.snapshot;

import java.util.ArrayList;
import java.util.List;

public record PrimaryRightOfUseSnapshotFiscalPeriodLengthRule(int maxLength) implements PrimaryRightOfUseSnapshotRule {
    @Override
    public List<String> check(PrimaryRightOfUseSnapshot item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
