package com.acme.finance.closeops.elimination.eliminationdraft;

import java.util.ArrayList;
import java.util.List;

public record CappedEliminationDraftChannelLengthRule(int maxLength) implements CappedEliminationDraftRule {
    @Override
    public List<String> check(CappedEliminationDraft item) {
        int size = item.getChannel().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("channel is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
