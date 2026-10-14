package com.acme.finance.credit.creditline.quota;

import java.util.ArrayList;
import java.util.List;

public record ManualCreditLineGroupChecksumLengthRule(int maxLength) implements ManualCreditLineGroupRule {
    @Override
    public List<String> check(ManualCreditLineGroup item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
