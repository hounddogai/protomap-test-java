package com.acme.finance.leasing.renewal.tier;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record RenewalAgreementAllowedTimezoneRule(List<String> allowed) implements RenewalAgreementRule {
    @Override
    public List<String> check(RenewalAgreement item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTimezone()))) {
            return new ArrayList<>(List.of(String.format("timezone %s is blocked", item.getTimezone())));
        }
        return new ArrayList<>();
    }
}
