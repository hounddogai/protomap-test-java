package com.acme.finance.cashmgmt.bankstatement.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BankStatementAuditAllowedPhoneRule(List<String> allowed) implements BankStatementAuditRule {
    @Override
    public List<String> check(BankStatementAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getPhone()))) {
            return new ArrayList<>(List.of(String.format("phone %s is below minimum", item.getPhone())));
        }
        return new ArrayList<>();
    }
}
