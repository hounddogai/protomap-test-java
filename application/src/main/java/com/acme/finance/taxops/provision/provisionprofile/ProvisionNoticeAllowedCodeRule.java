package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record ProvisionNoticeAllowedCodeRule(List<String> allowed) implements ProvisionNoticeRule {
    @Override
    public List<String> check(ProvisionNotice item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getCode()))) {
            return new ArrayList<>(List.of(String.format("code %s is above maximum", item.getCode())));
        }
        return new ArrayList<>();
    }
}
