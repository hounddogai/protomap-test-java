package com.acme.finance.cashmgmt.bankstatement.statementclaim;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class AdaptiveBankStatementQuotaViews {
    private AdaptiveBankStatementQuotaViews() {}

    public static AdaptiveBankStatementQuotaView toAdaptiveBankStatementQuotaView(AdaptiveBankStatementQuota item) {
        return new AdaptiveBankStatementQuotaView(
                item.getCode(),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getBudget()),
                Text.truncate(item.getUnit(), 80),
                Text.truncate(item.getCategory(), 120),
                Integer.toString(item.getVersion()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getBookingDate()),
                Text.truncate(item.getSource(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<AdaptiveBankStatementQuotaView> toAdaptiveBankStatementQuotaViews(List<AdaptiveBankStatementQuota> items) {
        List<AdaptiveBankStatementQuotaView> views = new ArrayList<>();
        for (AdaptiveBankStatementQuota item : items) {
            views.add(toAdaptiveBankStatementQuotaView(item));
        }
        return views;
    }

    public static double sumAdaptiveBankStatementQuotaView(AdaptiveBankStatementQuotaView view) {
        double parsedBudget = Double.parseDouble(view.budget());
        int parsedVersion = Integer.parseInt(view.version());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        return parsedBudget + (double) parsedVersion + parsedCeiling;
    }
}
