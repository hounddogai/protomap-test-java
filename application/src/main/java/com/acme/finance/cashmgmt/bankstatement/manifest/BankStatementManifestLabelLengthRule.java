package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.List;

public record BankStatementManifestLabelLengthRule(int maxLength) implements BankStatementManifestRule {
    @Override
    public List<String> check(BankStatementManifest item) {
        int size = item.getLabel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("label is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
