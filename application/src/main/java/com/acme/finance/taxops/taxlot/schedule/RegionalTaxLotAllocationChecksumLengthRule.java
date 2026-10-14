package com.acme.finance.taxops.taxlot.schedule;

import java.util.ArrayList;
import java.util.List;

public record RegionalTaxLotAllocationChecksumLengthRule(int maxLength) implements RegionalTaxLotAllocationRule {
    @Override
    public List<String> check(RegionalTaxLotAllocation item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
