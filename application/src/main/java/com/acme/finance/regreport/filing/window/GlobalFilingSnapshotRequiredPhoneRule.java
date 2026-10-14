package com.acme.finance.regreport.filing.window;

import java.util.ArrayList;
import java.util.List;

public record GlobalFilingSnapshotRequiredPhoneRule(String message) implements GlobalFilingSnapshotRule {
    @Override
    public List<String> check(GlobalFilingSnapshot item) {
        if ("".equals(item.getPhone().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
