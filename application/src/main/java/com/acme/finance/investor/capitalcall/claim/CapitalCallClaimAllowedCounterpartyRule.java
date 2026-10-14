package com.acme.finance.investor.capitalcall.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CapitalCallClaimAllowedCounterpartyRule(List<String> allowed) implements CapitalCallClaimRule {
    @Override
    public List<String> check(CapitalCallClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is out of range", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
