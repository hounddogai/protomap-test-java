package com.acme.finance.leasing.renewal.policy;

import java.util.ArrayList;
import java.util.List;

public record StrictRenewalPolicyTitleLengthRule(int maxLength) implements StrictRenewalPolicyRule {
    @Override
    public List<String> check(StrictRenewalPolicy item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
