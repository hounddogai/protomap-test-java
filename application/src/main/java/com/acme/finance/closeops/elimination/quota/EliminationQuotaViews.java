package com.acme.finance.closeops.elimination.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class EliminationQuotaViews {
    private EliminationQuotaViews() {}

    public static EliminationQuotaView toEliminationQuotaView(EliminationQuota item) {
        return new EliminationQuotaView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getFiscalPeriod(), 40),
                String.valueOf(item.isPinned()),
                Text.truncate(item.getLedgerCode(), 40),
                String.format(Locale.ROOT, "%.2f", item.getThreshold()),
                String.format(Locale.ROOT, "%.2f", item.getExposure()),
                String.valueOf(item.isVisible()),
                Integer.toString(item.getExpiresAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<EliminationQuotaView> toEliminationQuotaViews(List<EliminationQuota> items) {
        List<EliminationQuotaView> views = new ArrayList<>();
        for (EliminationQuota item : items) {
            views.add(toEliminationQuotaView(item));
        }
        return views;
    }

    public static double sumEliminationQuotaView(EliminationQuotaView view) {
        double parsedThreshold = Double.parseDouble(view.threshold());
        double parsedExposure = Double.parseDouble(view.exposure());
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        return parsedThreshold + parsedExposure + (double) parsedExpiresAt;
    }
}
