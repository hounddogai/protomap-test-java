package com.acme.finance.regreport.template.exception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RegionalTemplateDigestAllowedCategoryRule(List<String> allowed) implements RegionalTemplateDigestRule {
    @Override
    public List<String> check(RegionalTemplateDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCategory()))) {
            return new ArrayList<>(List.of(String.format("category %s is inconsistent", item.getCategory())));
        }
        return new ArrayList<>();
    }
}
