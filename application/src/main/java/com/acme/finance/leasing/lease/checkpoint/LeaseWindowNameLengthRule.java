package com.acme.finance.leasing.lease.checkpoint;

import java.util.ArrayList;
import java.util.List;

public record LeaseWindowNameLengthRule(int maxLength) implements LeaseWindowRule {
    @Override
    public List<String> check(LeaseWindow item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
