package com.acme.finance.leasing.lease.budget;

import java.util.ArrayList;
import java.util.List;

public record BatchedLeaseNoticeRequiredCodeRule(String message) implements BatchedLeaseNoticeRule {
    @Override
    public List<String> check(BatchedLeaseNotice item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
