package com.acme.finance.fpna.allocation.checkpoint;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DefaultAllocationLedgerAllowedExternalRefRule(
        List<String> allowed) implements DefaultAllocationLedgerRule {
    @Override
    public List<String> check(DefaultAllocationLedger item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getExternalRef()))) {
            return new ArrayList<>(List.of(String.format("external ref %s is below minimum", item.getExternalRef())));
        }
        return new ArrayList<>();
    }
}
