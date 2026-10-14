package com.acme.finance.regreport.template.window;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record WeightedTemplateDigestAllowedTimezoneRule(List<String> allowed) implements WeightedTemplateDigestRule {
    @Override
    public List<String> check(WeightedTemplateDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is above maximum", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
