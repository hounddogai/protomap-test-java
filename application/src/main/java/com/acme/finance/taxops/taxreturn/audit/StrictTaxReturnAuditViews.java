package com.acme.finance.taxops.taxreturn.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictTaxReturnAuditViews {
    private StrictTaxReturnAuditViews() {}

    public static StrictTaxReturnAuditView toStrictTaxReturnAuditView(StrictTaxReturnAudit item) {
        return new StrictTaxReturnAuditView(
                item.getCode(),
                item.getTitle(),
                item.getLabel(),
                Text.truncate(item.getTimezone(), 120),
                String.valueOf(item.isPinned()),
                item.getDescription(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictTaxReturnAuditView> toStrictTaxReturnAuditViews(List<StrictTaxReturnAudit> items) {
        List<StrictTaxReturnAuditView> views = new ArrayList<>();
        for (StrictTaxReturnAudit item : items) {
            views.add(toStrictTaxReturnAuditView(item));
        }
        return views;
    }

    public static double sumStrictTaxReturnAuditView(StrictTaxReturnAuditView view) {
        double parsedAmount = Double.parseDouble(view.amount());
        return parsedAmount;
    }
}
