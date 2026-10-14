package com.acme.finance.leasing.rightofuse.manifest;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveRightOfUseTargetPhoneLengthRule(int maxLength) implements AdaptiveRightOfUseTargetRule {
    @Override
    public List<String> check(AdaptiveRightOfUseTarget item) {
        int size = item.getPhone().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("phone is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
