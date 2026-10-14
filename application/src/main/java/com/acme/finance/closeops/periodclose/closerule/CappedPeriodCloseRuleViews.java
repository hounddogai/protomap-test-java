package com.acme.finance.closeops.periodclose.closerule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedPeriodCloseRuleViews {
    private CappedPeriodCloseRuleViews() {}

    public static CappedPeriodCloseRuleView toCappedPeriodCloseRuleView(CappedPeriodCloseRule item) {
        return new CappedPeriodCloseRuleView(
                item.getCode(),
                item.getLabel(),
                item.getOwnerId(),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getNotes(), 40),
                Text.truncate(item.getCostCenter(), 80),
                Integer.toString(item.getSequence()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                item.getGlAccount(),
                Text.truncate(item.getFiscalPeriod(), 40),
                Text.truncate(item.getReviewer(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedPeriodCloseRuleView> toCappedPeriodCloseRuleViews(List<CappedPeriodCloseRule> items) {
        List<CappedPeriodCloseRuleView> views = new ArrayList<>();
        for (CappedPeriodCloseRule item : items) {
            views.add(toCappedPeriodCloseRuleView(item));
        }
        return views;
    }

    public static double sumCappedPeriodCloseRuleView(CappedPeriodCloseRuleView view) {
        int parsedVersion = Integer.parseInt(view.versionText());
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedVersion + (double) parsedSequence + parsedPrincipal;
    }
}
