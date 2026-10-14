package com.acme.finance.regreport.template.policy;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record PendingTemplateDraftAllowedCodeRule(List<String> allowed) implements PendingTemplateDraftRule {
    @Override
    public List<String> check(PendingTemplateDraft item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is below minimum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
