package com.acme.finance.closeops.periodclose.summary;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class CappedPeriodCloseAuditViews {
    private CappedPeriodCloseAuditViews() {}

    public static CappedPeriodCloseAuditView toCappedPeriodCloseAuditView(CappedPeriodCloseAudit item) {
        return new CappedPeriodCloseAuditView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getRevision()),
                Text.truncate(item.getSummary(), 64),
                item.getChannel(),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<CappedPeriodCloseAuditView> toCappedPeriodCloseAuditViews(List<CappedPeriodCloseAudit> items) {
        List<CappedPeriodCloseAuditView> views = new ArrayList<>();
        for (CappedPeriodCloseAudit item : items) {
            views.add(toCappedPeriodCloseAuditView(item));
        }
        return views;
    }

    public static double sumCappedPeriodCloseAuditView(CappedPeriodCloseAuditView view) {
        int parsedRevision = Integer.parseInt(view.revision());
        double parsedInterestRate = Double.parseDouble(view.interestRate());
        double parsedMargin = Double.parseDouble(view.margin());
        return (double) parsedRevision + parsedInterestRate + parsedMargin;
    }
}
