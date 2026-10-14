package com.acme.finance.cashmgmt.bankstatement.statementoverride;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementOverrideAllowedGlAccountRule(
        List<String> allowed) implements FallbackBankStatementOverrideRule {
    @Override
    public List<String> check(FallbackBankStatementOverride item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is above maximum", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
