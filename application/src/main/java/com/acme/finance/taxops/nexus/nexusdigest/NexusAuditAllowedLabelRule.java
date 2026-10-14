package com.acme.finance.taxops.nexus.nexusdigest;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record NexusAuditAllowedLabelRule(List<String> allowed) implements NexusAuditRule {
    @Override
    public List<String> check(NexusAudit item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getLabel()))) {
            return new ArrayList<>(List.of(String.format("label %s is missing", item.getLabel())));
        }
        return new ArrayList<>();
    }
}
