package com.acme.finance.fpna.driver.agreement;

import java.util.ArrayList;
import java.util.List;

public record DriverAgreementPinnedGuardRule(double limit) implements DriverAgreementRule {
    @Override
    public List<String> check(DriverAgreement item) {
        if (item.isPinned() && item.getBudget() > limit) {
            return new ArrayList<>(List.of(
                    String.format("budget %s exceeds %s while pinned", item.getBudget(), limit)));
        }
        return new ArrayList<>();
    }
}
