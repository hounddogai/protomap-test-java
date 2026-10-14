package com.acme.finance.leasing.lease.rollup;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record LeaseDigestAllowedChannelRule(List<String> allowed) implements LeaseDigestRule {
    @Override
    public List<String> check(LeaseDigest item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getChannel()))) {
            return new ArrayList<>(List.of(String.format("channel %s is out of range", item.getChannel())));
        }
        return new ArrayList<>();
    }
}
