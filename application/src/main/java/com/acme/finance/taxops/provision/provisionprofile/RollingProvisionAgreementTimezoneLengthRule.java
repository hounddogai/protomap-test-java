package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record RollingProvisionAgreementTimezoneLengthRule(int maxLength) implements RollingProvisionAgreementRule {
    @Override
    public List<String> check(RollingProvisionAgreement item) {
        int size = item.getTimezone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("timezone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
