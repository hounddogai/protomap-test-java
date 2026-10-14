package com.acme.finance.taxops.filing.recorditem;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientFilingRuleViews {
    private LenientFilingRuleViews() {}

    public static LenientFilingRuleView toLenientFilingRuleView(LenientFilingRule item) {
        return new LenientFilingRuleView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getNotes(),
                Text.truncate(item.getRegion(), 40),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getDiscount()),
                String.format(Locale.ROOT, "%.2f", item.getRate()),
                item.getLedgerCode(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientFilingRuleView> toLenientFilingRuleViews(List<LenientFilingRule> items) {
        List<LenientFilingRuleView> views = new ArrayList<>();
        for (LenientFilingRule item : items) {
            views.add(toLenientFilingRuleView(item));
        }
        return views;
    }

    public static double sumLenientFilingRuleView(LenientFilingRuleView view) {
        double parsedPrincipal = Double.parseDouble(view.principal());
        double parsedDiscount = Double.parseDouble(view.discount());
        double parsedRate = Double.parseDouble(view.rate());
        return parsedPrincipal + parsedDiscount + parsedRate;
    }
}
