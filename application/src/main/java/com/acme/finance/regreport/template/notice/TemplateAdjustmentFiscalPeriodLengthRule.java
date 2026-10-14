package com.acme.finance.regreport.template.notice;

import java.util.ArrayList;
import java.util.List;

public record TemplateAdjustmentFiscalPeriodLengthRule(int maxLength) implements TemplateAdjustmentRule {
    @Override
    public List<String> check(TemplateAdjustment item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
