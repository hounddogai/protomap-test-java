package com.acme.finance.closeops.consolidation.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ScheduledConsolidationAllocationAllowedChecksumRule(
        List<String> allowed) implements ScheduledConsolidationAllocationRule {
    @Override
    public List<String> check(ScheduledConsolidationAllocation item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChecksum()))) {
            return new ArrayList<>(List.of(String.format("checksum %s is too long", item.getChecksum())));
        }
        return new ArrayList<>();
    }
}
