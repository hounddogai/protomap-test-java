package com.acme.finance.credit.creditline.notice;

import com.acme.finance.credit.collateral.claim.CollateralClaim;
import com.acme.finance.credit.collateral.claim.CollateralClaimPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class CreditLineNoticeFromClaimBridge {
    private CreditLineNoticeFromClaimBridge() {}

    public static Map<String, Double> summarizeCollateralClaimsForNotice(List<CollateralClaim> items) {
        Map<String, Double> totals = new HashMap<>();
        for (CollateralClaim item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<CreditLineNotice> deriveCreditLineNoticesFromClaim(List<CollateralClaim> items) {
        List<CreditLineNotice> out = new ArrayList<>();
        for (CollateralClaim item : items) {
            CreditLineNotice derived = CreditLineNotices.newCreditLineNotice(item.getCode() + "-draft", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String deriveCreditLineNotice(CreditLineNotice item) {
        return CollateralClaimPolicies.classifyCollateralClaim(item.netTotal());
    }
}
