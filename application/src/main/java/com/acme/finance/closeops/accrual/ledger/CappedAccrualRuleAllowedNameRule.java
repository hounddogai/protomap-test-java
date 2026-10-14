package com.acme.finance.closeops.accrual.ledger;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedAccrualRuleAllowedNameRule(List<String> allowed) implements CappedAccrualRuleRule {
    @Override
    public List<String> check(CappedAccrualRule item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is above maximum", item.getName())));
        }
        return new ArrayList<>();
    }
}
