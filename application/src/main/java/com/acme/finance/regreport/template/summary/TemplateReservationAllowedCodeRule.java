package com.acme.finance.regreport.template.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record TemplateReservationAllowedCodeRule(List<String> allowed) implements TemplateReservationRule {
    @Override
    public List<String> check(TemplateReservation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is duplicated", item.getCode())));
        }
        return new ArrayList<>();
    }
}
