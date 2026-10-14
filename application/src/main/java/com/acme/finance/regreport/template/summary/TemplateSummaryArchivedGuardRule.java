package com.acme.finance.regreport.template.summary;

import java.util.ArrayList;
import java.util.List;

public record TemplateSummaryArchivedGuardRule(int limit) implements TemplateSummaryRule {
    @Override
    public List<String> check(TemplateSummary item) {
        if (item.isArchived() && item.getVersion() > limit) {
            return new ArrayList<>(List.of(
                    String.format("version %s exceeds %s while archived", item.getVersion(), limit)));
        }
        return new ArrayList<>();
    }
}
