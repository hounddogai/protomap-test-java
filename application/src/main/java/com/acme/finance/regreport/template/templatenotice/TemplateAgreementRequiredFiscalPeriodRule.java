package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public record TemplateAgreementRequiredFiscalPeriodRule(String message) implements TemplateAgreementRule {
    @Override
    public List<String> check(TemplateAgreement item) {
        if ("".equals(item.getFiscalPeriod().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
