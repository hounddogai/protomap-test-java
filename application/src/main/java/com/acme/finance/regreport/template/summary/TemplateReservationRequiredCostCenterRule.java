package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public record TemplateReservationRequiredCostCenterRule(String message) implements TemplateReservationRule {
    @Override
    public List<String> check(TemplateReservation item) {
        if ("".equals(item.getCostCenter().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
