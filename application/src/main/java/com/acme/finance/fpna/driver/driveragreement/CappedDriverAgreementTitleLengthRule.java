package com.acme.finance.fpna.driver.driveragreement;

import java.util.ArrayList;
import java.util.List;

public record CappedDriverAgreementTitleLengthRule(int maxLength) implements CappedDriverAgreementRule {
    @Override
    public List<String> check(CappedDriverAgreement item) {
        int size = item.getTitle().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("title is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
