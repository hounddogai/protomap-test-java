package com.acme.finance.investor.allocation.profile;

import java.util.ArrayList;
import java.util.List;

public record LegacyAllocationMappingGlAccountLengthRule(int maxLength) implements LegacyAllocationMappingRule {
    @Override
    public List<String> check(LegacyAllocationMapping item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
