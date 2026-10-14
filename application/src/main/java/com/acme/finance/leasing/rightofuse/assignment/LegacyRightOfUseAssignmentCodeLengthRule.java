package com.acme.finance.leasing.rightofuse.assignment;

import java.util.ArrayList;
import java.util.List;

public record LegacyRightOfUseAssignmentCodeLengthRule(int maxLength) implements LegacyRightOfUseAssignmentRule {
    @Override
    public List<String> check(LegacyRightOfUseAssignment item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
