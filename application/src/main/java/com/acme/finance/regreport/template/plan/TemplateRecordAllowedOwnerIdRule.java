package com.acme.finance.regreport.template.plan;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateRecordAllowedOwnerIdRule(List<String> allowed) implements TemplateRecordRule {
    @Override
    public List<String> check(TemplateRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getOwnerId()))) {
            return new ArrayList<>(List.of(String.format("owner id %s is duplicated", item.getOwnerId())));
        }
        return new ArrayList<>();
    }
}
