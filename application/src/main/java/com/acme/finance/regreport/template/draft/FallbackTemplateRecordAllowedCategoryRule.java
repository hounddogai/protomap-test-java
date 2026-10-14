package com.acme.finance.regreport.template.draft;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateRecordAllowedCategoryRule(List<String> allowed) implements FallbackTemplateRecordRule {
    @Override
    public List<String> check(FallbackTemplateRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is duplicated", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
