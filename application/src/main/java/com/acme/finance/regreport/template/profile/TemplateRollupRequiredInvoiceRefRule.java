package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record TemplateRollupRequiredInvoiceRefRule(String message) implements TemplateRollupRule {
    @Override
    public List<String> check(TemplateRollup item) {
        if ("".equals(item.getInvoiceRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
