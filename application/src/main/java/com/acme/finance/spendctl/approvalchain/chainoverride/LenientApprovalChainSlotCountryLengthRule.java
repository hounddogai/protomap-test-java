package com.acme.finance.spendctl.approvalchain.chainoverride;

import java.util.ArrayList;
import java.util.List;

public record LenientApprovalChainSlotCountryLengthRule(int maxLength) implements LenientApprovalChainSlotRule {
    @Override
    public List<String> check(LenientApprovalChainSlot item) {
        int size = item.getCountry().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("country is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
