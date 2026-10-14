package com.acme.finance.closeops.elimination.audit;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LenientEliminationAuditViews {
    private LenientEliminationAuditViews() {}

    public static LenientEliminationAuditView toLenientEliminationAuditView(LenientEliminationAudit item) {
        return new LenientEliminationAuditView(
                Text.truncate(item.getCode(), 120),
                item.getName(),
                String.valueOf(item.isVisible()),
                item.getPhone(),
                Integer.toString(item.getRevision()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getValueDate()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LenientEliminationAuditView> toLenientEliminationAuditViews(List<LenientEliminationAudit> items) {
        List<LenientEliminationAuditView> views = new ArrayList<>();
        for (LenientEliminationAudit item : items) {
            views.add(toLenientEliminationAuditView(item));
        }
        return views;
    }

    public static double sumLenientEliminationAuditView(LenientEliminationAuditView view) {
        int parsedRevision = Integer.parseInt(view.revisionText());
        double parsedTaxRate = Double.parseDouble(view.taxRateText());
        double parsedPrincipal = Double.parseDouble(view.principalText());
        return (double) parsedRevision + parsedTaxRate + parsedPrincipal;
    }
}
