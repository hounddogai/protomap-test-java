package com.acme.finance.taxops.taxlot.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class TaxLotAuditViews {
    private TaxLotAuditViews() {}

    public static TaxLotAuditView toTaxLotAuditView(TaxLotAudit item) {
        return new TaxLotAuditView(
                Text.truncate(item.getCode(), 80),
                item.getName(),
                item.getSummary(),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isArchived()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<TaxLotAuditView> toTaxLotAuditViews(List<TaxLotAudit> items) {
        List<TaxLotAuditView> views = new ArrayList<>();
        for (TaxLotAudit item : items) {
            views.add(toTaxLotAuditView(item));
        }
        return views;
    }

    public static double sumTaxLotAuditView(TaxLotAuditView view) {
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        double parsedPrincipal = Double.parseDouble(view.principal());
        return (double) parsedCreatedAt + parsedPrincipal;
    }
}
