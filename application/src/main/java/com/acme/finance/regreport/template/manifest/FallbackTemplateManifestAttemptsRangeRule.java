package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateManifestAttemptsRangeRule(int min, int max) implements FallbackTemplateManifestRule {
    @Override
    public List<String> check(FallbackTemplateManifest item) {
        int value = item.getAttempts();
        if (value < min || value > max) {
            return new ArrayList<>(List.of(String.format("attempts %s is outside %s to %s", value, min, max)));
        }
        return new ArrayList<>();
    }
}
