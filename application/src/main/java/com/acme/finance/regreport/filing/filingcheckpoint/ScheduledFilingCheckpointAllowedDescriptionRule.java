package com.acme.finance.regreport.filing.filingcheckpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledFilingCheckpointAllowedDescriptionRule(
        List<String> allowed) implements ScheduledFilingCheckpointRule {
    @Override
    public List<String> check(ScheduledFilingCheckpoint item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getDescription()))) {
            return new ArrayList<>(List.of(String.format("description %s is not allowed", item.getDescription())));
        }
        return new ArrayList<>();
    }
}
