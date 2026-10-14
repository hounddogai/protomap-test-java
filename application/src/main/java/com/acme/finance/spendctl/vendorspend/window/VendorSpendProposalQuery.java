package com.acme.finance.spendctl.vendorspend.window;

import com.acme.finance.kit.collections.Lists;
import com.acme.finance.kit.text.Text;
import java.util.List;

/** Selects vendor spend proposals. Empty fields match all. */
public record VendorSpendProposalQuery(String title, int minVersion, List<String> statuses, int limit) {
    public boolean matches(VendorSpendProposal item) {
        if (!"".equals(title) && !Text.normalize(item.getTitle()).equals(Text.normalize(title))) {
            return false;
        }
        if (item.getVersion() < minVersion) {
            return false;
        }
        if (!statuses.isEmpty() && !statuses.contains(String.valueOf(item.getStatus()))) {
            return false;
        }
        return true;
    }

    public List<VendorSpendProposal> apply(List<VendorSpendProposal> items) {
        List<VendorSpendProposal> matched = Lists.filter(items, candidate -> matches(candidate));
        if (limit > 0 && matched.size() > limit) {
            return Lists.take(matched, limit);
        }
        return matched;
    }
}
