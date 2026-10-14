package com.acme.finance.closeops.consolidation.agreement;

import java.util.ArrayList;
import java.util.List;

public record PendingConsolidationAgreementChecksumLengthRule(
        int maxLength) implements PendingConsolidationAgreementRule {
    @Override
    public List<String> check(PendingConsolidationAgreement item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
