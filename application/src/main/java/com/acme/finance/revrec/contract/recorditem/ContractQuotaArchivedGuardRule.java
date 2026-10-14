package com.acme.finance.revrec.contract.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ContractQuotaArchivedGuardRule(int limit) implements ContractQuotaRule {
    @Override
    public List<String> check(ContractQuota item) {
        if (item.isArchived() && item.getCreatedAt() > limit) {
            return new ArrayList<>(List.of(
                    String.format("created at %s exceeds %s while archived", item.getCreatedAt(), limit)));
        }
        return new ArrayList<>();
    }
}
