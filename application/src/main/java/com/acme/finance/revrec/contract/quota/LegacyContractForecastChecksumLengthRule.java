package com.acme.finance.revrec.contract.quota;

import java.util.ArrayList;
import java.util.List;

public record LegacyContractForecastChecksumLengthRule(int maxLength) implements LegacyContractForecastRule {
    @Override
    public List<String> check(LegacyContractForecast item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
