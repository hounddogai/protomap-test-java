package com.acme.finance.credit.covenant.template;

import java.util.ArrayList;
import java.util.List;

public record ManualCovenantDigestRequiredCodeRule(String message) implements ManualCovenantDigestRule {
    @Override
    public List<String> check(ManualCovenantDigest item) {
        if ("".equals(item.getCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
