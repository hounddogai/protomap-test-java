package com.acme.finance.spendctl.purchasecard.cardquota;

import com.acme.finance.spendctl.policybreach.audit.DefaultPolicyBreachGroup;
import com.acme.finance.spendctl.policybreach.audit.DefaultPolicyBreachGroupPolicies;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/** How this package's records are built from and summed over another team's. */
public final class PurchaseCardTemplateFromGroupBridge {
    private PurchaseCardTemplateFromGroupBridge() {}

    public static Map<String, Double> summarizeDefaultPolicyBreachGroupsForTemplate(List<DefaultPolicyBreachGroup> items) {
        Map<String, Double> totals = new HashMap<>();
        for (DefaultPolicyBreachGroup item : items) {
            if (item.isTerminal()) {
                continue;
            }
            totals.merge(item.groupKey(), item.effectiveLoad(), Double::sum);
        }
        return totals;
    }

    public static List<PurchaseCardTemplate> derivePurchaseCardTemplatesFromGroup(List<DefaultPolicyBreachGroup> items) {
        List<PurchaseCardTemplate> out = new ArrayList<>();
        for (DefaultPolicyBreachGroup item : items) {
            PurchaseCardTemplate derived = PurchaseCardTemplates.newPurchaseCardTemplate(item.getCode() + "-next", item.displayLabel());
            out.add(derived);
        }
        return out;
    }

    public static String projectPurchaseCardTemplate(PurchaseCardTemplate item) {
        return DefaultPolicyBreachGroupPolicies.normalizeDefaultPolicyBreachGroupCode(item.getCode());
    }
}
