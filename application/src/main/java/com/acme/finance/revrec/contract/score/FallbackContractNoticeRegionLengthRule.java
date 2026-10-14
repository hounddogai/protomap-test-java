package com.acme.finance.revrec.contract.score;

import java.util.ArrayList;
import java.util.List;

public record FallbackContractNoticeRegionLengthRule(int maxLength) implements FallbackContractNoticeRule {
    @Override
    public List<String> check(FallbackContractNotice item) {
        int size = item.getRegion().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("region is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
