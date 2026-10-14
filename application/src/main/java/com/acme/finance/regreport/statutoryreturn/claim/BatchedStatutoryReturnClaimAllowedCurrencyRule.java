package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record BatchedStatutoryReturnClaimAllowedCurrencyRule(
        List<String> allowed) implements BatchedStatutoryReturnClaimRule {
    @Override
    public List<String> check(BatchedStatutoryReturnClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCurrency()))) {
            return new ArrayList<>(List.of(String.format("currency %s is stale", item.getCurrency())));
        }
        return new ArrayList<>();
    }
}
