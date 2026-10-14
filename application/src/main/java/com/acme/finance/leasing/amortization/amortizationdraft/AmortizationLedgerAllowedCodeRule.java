package com.acme.finance.leasing.amortization.amortizationdraft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record AmortizationLedgerAllowedCodeRule(List<String> allowed) implements AmortizationLedgerRule {
    @Override
    public List<String> check(AmortizationLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
