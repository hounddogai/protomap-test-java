package com.acme.finance.spendctl.purchasecard.schedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PurchaseCardRuleViews {
    private PurchaseCardRuleViews() {}

    public static PurchaseCardRuleView toPurchaseCardRuleView(PurchaseCardRule item) {
        return new PurchaseCardRuleView(
                Text.truncate(item.getCode(), 64),
                item.getTitle(),
                item.getGlAccount(),
                Text.truncate(item.getCostCenter(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getSequence()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PurchaseCardRuleView> toPurchaseCardRuleViews(List<PurchaseCardRule> items) {
        List<PurchaseCardRuleView> views = new ArrayList<>();
        for (PurchaseCardRule item : items) {
            views.add(toPurchaseCardRuleView(item));
        }
        return views;
    }

    public static double sumPurchaseCardRuleView(PurchaseCardRuleView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        double parsedPrincipal = Double.parseDouble(view.principal());
        int parsedSequence = Integer.parseInt(view.sequence());
        return parsedApprovalLimit + parsedPrincipal + (double) parsedSequence;
    }
}
