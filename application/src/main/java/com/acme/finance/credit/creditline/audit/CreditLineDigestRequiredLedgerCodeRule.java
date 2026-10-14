package com.acme.finance.credit.creditline.audit;

import java.util.ArrayList;
import java.util.List;

public record CreditLineDigestRequiredLedgerCodeRule(String message) implements CreditLineDigestRule {
    @Override
    public List<String> check(CreditLineDigest item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
