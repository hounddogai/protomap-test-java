package com.acme.finance.cashmgmt.bankstatement.manifest;

import java.util.ArrayList;
import java.util.List;

public record BankStatementManifestGlAccountLengthRule(int maxLength) implements BankStatementManifestRule {
    @Override
    public List<String> check(BankStatementManifest item) {
        int size = item.getGlAccount().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("gl account is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
