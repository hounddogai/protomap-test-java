package com.acme.finance.revrec.contract.segment;

import com.acme.finance.revrec.standaloneprice.pricemanifest.AdaptiveStandalonePriceQuotaPolicies;
import com.acme.finance.revrec.standaloneprice.pricemanifest.LenientStandalonePriceSlot;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class ContractPolicyFromSlotBridge {
    private ContractPolicyFromSlotBridge() {}

    public static Map<String, Double> summarizeLenientStandalonePriceSlotsForPolicy(List<LenientStandalonePriceSlot> items) {
        Map<String, Double> totals = new HashMap<>();
        for (LenientStandalonePriceSlot item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveVolume(), Double::sum);
        }
        return totals;
    }

    public static List<ContractPolicy> deriveContractPoliciesFromSlot(List<LenientStandalonePriceSlot> items) {
        List<ContractPolicy> out = new ArrayList<>();
        for (LenientStandalonePriceSlot item : items) {
            ContractPolicy derived = ContractPolicies.newContractPolicy(item.getCode() + "-copy", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static double deriveContractPolicy(ContractPolicy item) {
        return AdaptiveStandalonePriceQuotaPolicies.adaptiveStandalonePriceQuotaWeight(6, true);
    }
}
