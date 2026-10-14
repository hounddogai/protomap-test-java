package com.acme.finance.revrec.contract.baseline;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackContractExceptionAllowedCounterpartyRule(
        List<String> allowed) implements FallbackContractExceptionRule {
    @Override
    public List<String> check(FallbackContractException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is too long", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
