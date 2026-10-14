package com.acme.finance.fpna.variance.profile;

import java.util.ArrayList;
import java.util.List;

public record VarianceSnapshotChannelLengthRule(int maxLength) implements VarianceSnapshotRule {
    @Override
    public List<String> check(VarianceSnapshot item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
