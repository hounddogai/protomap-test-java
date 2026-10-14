package com.acme.finance.regreport.statutoryreturn.assignment;

import java.util.ArrayList;
import java.util.List;

public record SeasonalStatutoryReturnLedgerChecksumLengthRule(
        int maxLength) implements SeasonalStatutoryReturnLedgerRule {
    @Override
    public List<String> check(SeasonalStatutoryReturnLedger item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
