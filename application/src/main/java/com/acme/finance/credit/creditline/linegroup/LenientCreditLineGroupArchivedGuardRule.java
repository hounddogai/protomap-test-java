package com.acme.finance.credit.creditline.linegroup;

import java.util.ArrayList;
import java.util.List;

public record LenientCreditLineGroupArchivedGuardRule(int limit) implements LenientCreditLineGroupRule {
    @Override
    public List<String> check(LenientCreditLineGroup item) {
        if (item.isArchived() && item.getRevision() > limit) {
            return new ArrayList<>(List.of(
                    String.format("revision %s exceeds %s while archived", item.getRevision(), limit)));
        }
        return new ArrayList<>();
    }
}
