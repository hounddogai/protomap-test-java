package com.acme.finance.regreport.template.window;

import java.util.ArrayList;
import java.util.List;

public record TemplateWindowActiveGuardRule(double limit) implements TemplateWindowRule {
    @Override
    public List<String> check(TemplateWindow item) {
        if (item.isActive() && item.getExposure() > limit) {
            return new ArrayList<>(List.of(
                    String.format("exposure %s exceeds %s while active", item.getExposure(), limit)));
        }
        return new ArrayList<>();
    }
}
