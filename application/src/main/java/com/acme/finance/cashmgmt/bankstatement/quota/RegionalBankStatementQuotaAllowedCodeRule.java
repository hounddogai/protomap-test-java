package com.acme.finance.cashmgmt.bankstatement.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalBankStatementQuotaAllowedCodeRule(
        List<String> allowed) implements RegionalBankStatementQuotaRule {
    @Override
    public List<String> check(RegionalBankStatementQuota item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is stale", item.getCode())));
        }
        return new ArrayList<>();
    }
}
