package com.acme.finance.leasing.rightofuse.segment;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseAssignmentSourceLengthRule(int maxLength) implements RightOfUseAssignmentRule {
    @Override
    public List<String> check(RightOfUseAssignment item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
