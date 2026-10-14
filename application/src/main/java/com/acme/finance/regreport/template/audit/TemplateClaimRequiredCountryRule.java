package com.acme.finance.regreport.template.audit;

import java.util.ArrayList;
import java.util.List;

public record TemplateClaimRequiredCountryRule(String message) implements TemplateClaimRule {
    @Override
    public List<String> check(TemplateClaim item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
