package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record PendingProvisionProfileContactEmailLengthRule(int maxLength) implements PendingProvisionProfileRule {
    @Override
    public List<String> check(PendingProvisionProfile item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
