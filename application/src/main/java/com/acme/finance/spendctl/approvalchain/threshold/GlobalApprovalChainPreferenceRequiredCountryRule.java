package com.acme.finance.spendctl.approvalchain.threshold;

import java.util.ArrayList;
import java.util.List;

public record GlobalApprovalChainPreferenceRequiredCountryRule(
        String message) implements GlobalApprovalChainPreferenceRule {
    @Override
    public List<String> check(GlobalApprovalChainPreference item) {
        if ("".equals(item.getCountry().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
