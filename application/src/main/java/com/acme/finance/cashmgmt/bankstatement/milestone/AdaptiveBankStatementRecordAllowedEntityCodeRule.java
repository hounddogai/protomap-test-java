package com.acme.finance.cashmgmt.bankstatement.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AdaptiveBankStatementRecordAllowedEntityCodeRule(
        List<String> allowed) implements AdaptiveBankStatementRecordRule {
    @Override
    public List<String> check(AdaptiveBankStatementRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is out of range", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
