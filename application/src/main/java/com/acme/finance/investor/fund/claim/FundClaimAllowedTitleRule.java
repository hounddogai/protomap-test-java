package com.acme.finance.investor.fund.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FundClaimAllowedTitleRule(List<String> allowed) implements FundClaimRule {
    @Override
    public List<String> check(FundClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getTitle()))) {
            return new ArrayList<>(List.of(String.format("title %s is below minimum", item.getTitle())));
        }
        return new ArrayList<>();
    }
}
