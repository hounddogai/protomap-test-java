package com.acme.finance.credit.creditline.segment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CreditLineLedgerAllowedNameRule(List<String> allowed) implements CreditLineLedgerRule {
    @Override
    public List<String> check(CreditLineLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getName()))) {
            return new ArrayList<>(List.of(String.format("name %s is expired", item.getName())));
        }
        return new ArrayList<>();
    }
}
