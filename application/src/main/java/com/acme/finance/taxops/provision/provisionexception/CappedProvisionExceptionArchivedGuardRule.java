package com.acme.finance.taxops.provision.provisionexception;

import java.util.ArrayList;
import java.util.List;

public record CappedProvisionExceptionArchivedGuardRule(double limit) implements CappedProvisionExceptionRule {
    @Override
    public List<String> check(CappedProvisionException item) {
        if (item.isArchived() && item.getScore() > limit) {
            return new ArrayList<>(List.of(
                    String.format("score %s exceeds %s while archived", item.getScore(), limit)));
        }
        return new ArrayList<>();
    }
}
