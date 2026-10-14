package com.acme.finance.fpna.driver.quota;

import java.util.ArrayList;
import java.util.List;

public record DriverQuotaTitleLengthRule(int maxLength) implements DriverQuotaRule {
    @Override
    public List<String> check(DriverQuota item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
