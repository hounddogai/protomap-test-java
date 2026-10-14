package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantDigestCodeLengthRule(int maxLength) implements ManualCovenantDigestRule {
    @Override
    public List<String> check(ManualCovenantDigest item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
