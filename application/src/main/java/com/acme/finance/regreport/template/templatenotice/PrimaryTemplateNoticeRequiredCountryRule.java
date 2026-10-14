package com.acme.finance.regreport.template.templatenotice;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTemplateNoticeRequiredCountryRule(String message) implements PrimaryTemplateNoticeRule {
    @Override
    public List<String> check(PrimaryTemplateNotice item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
