package com.acme.finance.leasing.amortization.reservation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ManualAmortizationClaimAllowedChannelRule(List<String> allowed) implements ManualAmortizationClaimRule {
    @Override
    public List<String> check(ManualAmortizationClaim item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is expired", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
