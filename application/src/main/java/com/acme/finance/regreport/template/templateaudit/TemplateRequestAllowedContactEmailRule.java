package com.acme.finance.regreport.template.templateaudit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateRequestAllowedContactEmailRule(List<String> allowed) implements TemplateRequestRule {
    @Override
    public List<String> check(TemplateRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getContactEmail()))) {
            return new ArrayList<>(List.of(String.format("contact email %s is expired", item.getContactEmail())));
        }
        return new ArrayList<>();
    }
}
