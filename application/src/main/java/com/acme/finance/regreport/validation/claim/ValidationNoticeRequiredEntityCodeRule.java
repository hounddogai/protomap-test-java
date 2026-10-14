package com.acme.finance.regreport.validation.claim;

import java.util.ArrayList;
import java.util.List;

public record ValidationNoticeRequiredEntityCodeRule(String message) implements ValidationNoticeRule {
    @Override
    public List<String> check(ValidationNotice item) {
        if ("".equals(item.getEntityCode().strip())) {
            return new ArrayList<>(List.of(message));
        }
        return new ArrayList<>();
    }
}
