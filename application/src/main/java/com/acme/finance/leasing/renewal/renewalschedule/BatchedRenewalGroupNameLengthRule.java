package com.acme.finance.leasing.renewal.renewalschedule;

import java.util.ArrayList;
import java.util.List;

public record BatchedRenewalGroupNameLengthRule(int maxLength) implements BatchedRenewalGroupRule {
    @Override
    public List<String> check(BatchedRenewalGroup item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
