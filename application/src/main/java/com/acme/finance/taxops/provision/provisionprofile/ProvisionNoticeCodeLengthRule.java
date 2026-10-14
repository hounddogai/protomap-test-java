package com.acme.finance.taxops.provision.provisionprofile;

import java.util.ArrayList;
import java.util.List;

public record ProvisionNoticeCodeLengthRule(int maxLength) implements ProvisionNoticeRule {
    @Override
    public List<String> check(ProvisionNotice item) {
        int size = item.getCode().length();
        if (size > maxLength) {
            return new ArrayList<>(List.of(String.format("code is %s characters, more than %s", size, maxLength)));
        }
        return new ArrayList<>();
    }
}
