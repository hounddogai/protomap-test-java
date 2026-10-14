package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public record TemplateReservationRequiredTitleRule(String message) implements TemplateReservationRule {
    @Override
    public List<String> check(TemplateReservation item) {
        if ("".equals(item.getTitle().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
