package com.acme.finance.regreport.validation.validationrequest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record GlobalValidationRequestAllowedTitleRule(List<String> allowed) implements GlobalValidationRequestRule {
    @Override
    public List<String> check(GlobalValidationRequest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is above maximum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
