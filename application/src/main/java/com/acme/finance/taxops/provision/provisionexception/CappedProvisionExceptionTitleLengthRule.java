package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record CappedProvisionExceptionTitleLengthRule(int maxLength) implements CappedProvisionExceptionRule {
    @Override
    public List<String> check(CappedProvisionException item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
