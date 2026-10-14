package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StrictBankStatementClaimAllowedNameRule(List<String> allowed) implements StrictBankStatementClaimRule {
    @Override
    public List<String> check(StrictBankStatementClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is too long", item.getName())));
        }
        return new ArrayList<>();
    }
}
