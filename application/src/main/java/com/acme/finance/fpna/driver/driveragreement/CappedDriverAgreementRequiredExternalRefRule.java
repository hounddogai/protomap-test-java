package com.acme.finance.fpna.driver.driveragreement;

import java.util.ArrayList;
import java.util.List;

public record CappedDriverAgreementRequiredExternalRefRule(String message) implements CappedDriverAgreementRule {
    @Override
    public List<String> check(CappedDriverAgreement item) {
        if ("".equals(item.getExternalRef().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
