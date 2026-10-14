package com.acme.finance.regreport.statutoryreturn.template;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record StatutoryReturnTemplateAllowedSummaryRule(List<String> allowed) implements StatutoryReturnTemplateRule {
    @Override
    public List<String> check(StatutoryReturnTemplate item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSummary()))) {
            return new ArrayList<>(List.of(String.format("summary %s is out of range", item.getSummary())));
        }
        return new ArrayList<>();
    }
}
