package com.acme.finance.taxops.taxlot.preference;

import java.util.ArrayList;
import java.util.List;

public record PrimaryTaxLotThresholdChannelLengthRule(int maxLength) implements PrimaryTaxLotThresholdRule {
    @Override
    public List<String> check(PrimaryTaxLotThreshold item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
