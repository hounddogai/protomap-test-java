package com.acme.finance.investor.fund.proposal;

import java.util.ArrayList;
import java.util.List;

public record GlobalFundSlotRegionLengthRule(int maxLength) implements GlobalFundSlotRule {
    @Override
    public List<String> check(GlobalFundSlot item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
