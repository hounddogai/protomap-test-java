package com.acme.finance.regreport.template.profile;

import java.util.ArrayList;
import java.util.List;

public record TemplateProfileVersionRangeRule(int min, int max) implements TemplateProfileRule {
    @Override
    public List<String> check(TemplateProfile item) {
        int value = item.getVersion();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("version %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
