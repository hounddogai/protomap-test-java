package com.acme.finance.fpna.driver.agreement;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record DriverAgreementAllowedEntityCodeRule(List<String> allowed) implements DriverAgreementRule {
    @Override
    public List<String> check(DriverAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getEntityCode()))) {
            return new ArrayList<>(List.of(String.format("entity code %s is expired", item.getEntityCode())));
        }
        return new ArrayList<>();
    }
}
