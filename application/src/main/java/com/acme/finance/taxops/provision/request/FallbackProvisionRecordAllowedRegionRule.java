package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;

public record FallbackProvisionRecordAllowedRegionRule(List<String> allowed) implements FallbackProvisionRecordRule {
    @Override
    public List<String> check(FallbackProvisionRecord item) {
        if (allowed.isEmpty()) {
            return new ArrayList<>();
        }
        if (!allowed.contains(Text.normalize(item.getRegion()))) {
            return new ArrayList<>(List.of(String.format("region %s is unknown", item.getRegion())));
        }
        return new ArrayList<>();
    }
}
