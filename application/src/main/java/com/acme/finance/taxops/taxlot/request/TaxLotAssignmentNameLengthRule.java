package com.acme.finance.taxops.taxlot.request;

import java.util.ArrayList;
import java.util.List;

public record TaxLotAssignmentNameLengthRule(int maxLength) implements TaxLotAssignmentRule {
    @Override
    public List<String> check(TaxLotAssignment item) {
        int size = item.getName().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("name is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
