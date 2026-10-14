package com.acme.finance.regreport.template.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateClaimAllowedTitleRule(List<String> allowed) implements TemplateClaimRule {
    @Override
    public List<String> check(TemplateClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is missing", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
