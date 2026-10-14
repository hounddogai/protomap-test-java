package com.acme.finance.taxops.provision.summary;

import java.util.ArrayList;
import java.util.List;

public record GlobalProvisionBaselineTitleLengthRule(int maxLength) implements GlobalProvisionBaselineRule {
    @Override
    public List<String> check(GlobalProvisionBaseline item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
