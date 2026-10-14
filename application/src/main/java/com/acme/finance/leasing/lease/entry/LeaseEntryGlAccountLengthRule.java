package com.acme.finance.leasing.lease.entry;

import java.util.ArrayList;
import java.util.List;

public record LeaseEntryGlAccountLengthRule(int maxLength) implements LeaseEntryRule {
    @Override
    public List<String> check(LeaseEntry item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
