package com.acme.finance.taxops.taxreturn.group;

import java.util.ArrayList;
import java.util.List;

public record TaxReturnGroupArchivedGuardRule(int limit) implements TaxReturnGroupRule {
    @Override
    public List<String> check(TaxReturnGroup item) {
        if (item.isArchived() && item.getBookingDate() > limit) {
            return new ArrayList<>(List.of(
                    String.format("booking date %s exceeds %s while archived", item.getBookingDate(), limit)));
        }
        return new ArrayList<>();
    }
}
