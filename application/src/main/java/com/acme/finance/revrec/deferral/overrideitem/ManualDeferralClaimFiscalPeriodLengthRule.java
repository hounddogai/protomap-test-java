package com.acme.finance.revrec.deferral.overrideitem;

import java.util.ArrayList;
import java.util.List;

public record ManualDeferralClaimFiscalPeriodLengthRule(int maxLength) implements ManualDeferralClaimRule {
    @Override
    public List<String> check(ManualDeferralClaim item) {
        int size = item.getFiscalPeriod().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(
                    String.format("fiscal period is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
