package com.acme.finance.regreport.validation.milestone;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackValidationDraftAllowedCounterpartyRule(
        List<String> allowed) implements FallbackValidationDraftRule {
    @Override
    public List<String> check(FallbackValidationDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCounterparty()))) {
            return new ArrayList<>(List.of(String.format("counterparty %s is too long", item.getCounterparty())));
        }
        return new ArrayList<>();
    }
}
