package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateMappingAllowedUnitRule(List<String> allowed) implements TemplateMappingRule {
    @Override
    public List<String> check(TemplateMapping item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getUnit()))) {
            return new ArrayList<>(List.of(String.format("unit %s is unknown", item.getUnit())));
        }
        return new ArrayList<>();
    }
}
