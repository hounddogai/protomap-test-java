package com.acme.finance.taxops.nexus.recorditem;

import java.util.ArrayList;
import java.util.List;

public record ManualNexusRecordRegionLengthRule(int maxLength) implements ManualNexusRecordRule {
    @Override
    public List<String> check(ManualNexusRecord item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
