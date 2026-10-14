package com.acme.finance.leasing.rightofuse.digest;

import com.acme.finance.leasing.lease.agreement.LeaseAgreementPolicies;
import com.acme.finance.leasing.lease.agreement.LeaseTemplate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class RightOfUseDigestFromTemplateBridge {
    private RightOfUseDigestFromTemplateBridge() {}

    public static Map<String, Double> summarizeLeaseTemplatesForDigest(List<LeaseTemplate> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LeaseTemplate item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.projectedLoad(), Double::sum);
        }
        return totals;
    }

    public static List<RightOfUseDigest> deriveRightOfUseDigestsFromTemplate(List<LeaseTemplate> items) {
        List<RightOfUseDigest> out = new ArrayList<>();
        for (LeaseTemplate item : items) {
            RightOfUseDigest derived = RightOfUseDigests.newRightOfUseDigest(item.getCode() + "-draft", item.label());
            out.add(derived);
        }
        return out;
    }

    public static String summarizeRightOfUseDigest(RightOfUseDigest item) {
        return LeaseAgreementPolicies.leaseAgreementBucket(item.projectedValue());
    }
}
