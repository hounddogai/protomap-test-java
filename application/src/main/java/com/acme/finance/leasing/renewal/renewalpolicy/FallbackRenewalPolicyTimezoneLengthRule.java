package com.acme.finance.leasing.renewal.renewalpolicy;

import java.util.ArrayList;
import java.util.List;

public record FallbackRenewalPolicyTimezoneLengthRule(int maxLength) implements FallbackRenewalPolicyRule {
    @Override
    public List<String> check(FallbackRenewalPolicy item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
