package com.acme.finance.investor.allocation.metric;

import java.util.ArrayList;
import java.util.List;

public record RegionalAllocationItemSourceLengthRule(int maxLength) implements RegionalAllocationItemRule {
    @Override
    public List<String> check(RegionalAllocationItem item) {
        int size = item.getSource().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("source is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
