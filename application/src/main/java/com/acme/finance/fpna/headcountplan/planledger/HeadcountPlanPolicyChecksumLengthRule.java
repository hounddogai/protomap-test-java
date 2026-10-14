package com.acme.finance.fpna.headcountplan.planledger;

import java.util.ArrayList;
import java.util.List;

public record HeadcountPlanPolicyChecksumLengthRule(int maxLength) implements HeadcountPlanPolicyRule {
    @Override
    public List<String> check(HeadcountPlanPolicy item) {
        int size = item.getChecksum().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("checksum is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
