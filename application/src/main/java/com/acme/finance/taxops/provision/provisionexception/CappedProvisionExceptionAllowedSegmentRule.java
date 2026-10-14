package com.acme.finance.taxops.provision.provisionexception;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record CappedProvisionExceptionAllowedSegmentRule(List<String> allowed) implements CappedProvisionExceptionRule {
    @Override
    public List<String> check(CappedProvisionException item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getSegment()))) {
            return new ArrayList<>(List.of(String.format("segment %s is above maximum", item.getSegment())));
        }
        return new ArrayList<>();
    }
}
