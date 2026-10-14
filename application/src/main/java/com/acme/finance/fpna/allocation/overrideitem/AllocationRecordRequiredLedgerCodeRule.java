package com.acme.finance.fpna.allocation.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record AllocationRecordRequiredLedgerCodeRule(String message) implements AllocationRecordRule {
    @Override
    public List<String> check(AllocationRecord item) {
        if ("".equals(item.getLedgerCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
