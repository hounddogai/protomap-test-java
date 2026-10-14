package com.acme.finance.regreport.statutoryreturn.assignment;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnMappingAllowedLabelRule(List<String> allowed) implements StatutoryReturnMappingRule {
    @Override
    public List<String> check(StatutoryReturnMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is above maximum", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
