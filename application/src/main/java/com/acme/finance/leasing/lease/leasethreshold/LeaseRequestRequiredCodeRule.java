package com.acme.finance.leasing.lease.leasethreshold;

import java.util.ArrayList;
import java.util.List;

public record LeaseRequestRequiredCodeRule(String message) implements LeaseRequestRule {
    @Override
    public List<String> check(LeaseRequest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
