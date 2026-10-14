package com.acme.finance.regreport.template.manifest;

import java.util.ArrayList;
import java.util.List;

public record FallbackTemplateManifestArchivedGuardRule(int limit) implements FallbackTemplateManifestRule {
    @Override
    public List<String> check(FallbackTemplateManifest item) {
        if (item.isArchived() && item.getAttempts() > limit) {
            return new ArrayList<>(List.of(
                    String.format("attempts %s exceeds %s while archived", item.getAttempts(), limit)));
        }
        return new ArrayList<>();
    }
}
