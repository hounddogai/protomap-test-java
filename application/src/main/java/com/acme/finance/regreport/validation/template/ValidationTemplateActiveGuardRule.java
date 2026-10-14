package com.acme.finance.regreport.validation.template;

import java.util.ArrayList;
import java.util.List;

public record ValidationTemplateActiveGuardRule(int limit) implements ValidationTemplateRule {
    @Override
    public List<String> check(ValidationTemplate item) {
        if (item.isActive() && item.getCapacity() > limit) {
            return new ArrayList<>(List.of(
                    String.format("capacity %s exceeds %s while active", item.getCapacity(), limit)));
        }
        return new ArrayList<>();
    }
}
