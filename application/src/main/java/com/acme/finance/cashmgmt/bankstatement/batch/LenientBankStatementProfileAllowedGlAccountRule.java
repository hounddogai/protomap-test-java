package com.acme.finance.cashmgmt.bankstatement.batch;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LenientBankStatementProfileAllowedGlAccountRule(
        List<String> allowed) implements LenientBankStatementProfileRule {
    @Override
    public List<String> check(LenientBankStatementProfile item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getGlAccount()))) {
            return new ArrayList<>(List.of(String.format("gl account %s is expired", item.getGlAccount())));
        }
        return new ArrayList<>();
    }
}
