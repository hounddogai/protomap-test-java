package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateTierCounterpartyLengthRule(int maxLength) implements AdaptiveTemplateTierRule {
    @Override
    public List<String> check(AdaptiveTemplateTier item) {
        int size = item.getCounterparty().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("counterparty is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
