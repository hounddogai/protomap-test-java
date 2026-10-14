package com.acme.finance.leasing.lease.recorditem;

import java.util.ArrayList;
import java.util.List;

public record PendingLeaseRecordTitleLengthRule(int maxLength) implements PendingLeaseRecordRule {
    @Override
    public List<String> check(PendingLeaseRecord item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
