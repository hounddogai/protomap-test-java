package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateTierRequiredCounterpartyRule(String message) implements AdaptiveTemplateTierRule {
    @Override
    public List<String> check(AdaptiveTemplateTier item) {
        if ("".equals(item.getCounterparty().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
