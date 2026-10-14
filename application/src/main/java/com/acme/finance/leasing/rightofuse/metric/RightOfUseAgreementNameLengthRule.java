package com.acme.finance.leasing.rightofuse.metric;

import java.util.ArrayList;
import java.util.List;

public record RightOfUseAgreementNameLengthRule(int maxLength) implements RightOfUseAgreementRule {
    @Override
    public List<String> check(RightOfUseAgreement item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
