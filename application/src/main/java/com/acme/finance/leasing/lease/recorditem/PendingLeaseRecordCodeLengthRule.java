package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseRecordCodeLengthRule(int maxLength) implements PendingLeaseRecordRule {
    @Override
    public List<String> check(PendingLeaseRecord item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
