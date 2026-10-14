package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateBaselineAllowedLabelRule(List<String> allowed) implements TemplateBaselineRule {
    @Override
    public List<String> check(TemplateBaseline item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is expired", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
