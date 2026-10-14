package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public record DefaultTemplateAdjustmentContactEmailLengthRule(int maxLength) implements DefaultTemplateAdjustmentRule {
    @Override
    public List<String> check(DefaultTemplateAdjustment item) {
        int size = item.getContactEmail().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("contact email is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
