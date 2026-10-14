package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackBankStatementRecordAllowedPhoneRule(
        List<String> allowed) implements FallbackBankStatementRecordRule {
    @Override
    public List<String> check(FallbackBankStatementRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is too long", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
