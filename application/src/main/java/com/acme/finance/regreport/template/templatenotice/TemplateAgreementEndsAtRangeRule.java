package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public record TemplateAgreementEndsAtRangeRule(int min, int max) implements TemplateAgreementRule {
    @Override
    public List<String> check(TemplateAgreement item) {
        int value = item.getEndsAt();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("ends at %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
