package com.acme.finance.regreport.template.allocation;

import java.util.ArrayList;
import java.util.List;

public record AdaptiveTemplateSlotRequiredNameRule(String message) implements AdaptiveTemplateSlotRule {
    @Override
    public List<String> check(AdaptiveTemplateSlot item) {
        if ("".equals(item.getName().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
