package com.acme.finance.spendctl.spendlimit.proposal;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PrimarySpendLimitQuotaViews {
    private PrimarySpendLimitQuotaViews() {}

    public static PrimarySpendLimitQuotaView toPrimarySpendLimitQuotaView(PrimarySpendLimitQuota item) {
        return new PrimarySpendLimitQuotaView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getGraceDays()),
                String.format(Locale.ROOT, "%.2f", item.getWeight()),
                item.getOwnerId(),
                Text.truncate(item.getLabel(), 40),
                item.getEntityCode(),
                Integer.toString(item.getPriority()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PrimarySpendLimitQuotaView> toPrimarySpendLimitQuotaViews(List<PrimarySpendLimitQuota> items) {
        List<PrimarySpendLimitQuotaView> views = new ArrayList<>();
        for (PrimarySpendLimitQuota item : items) {
            views.add(toPrimarySpendLimitQuotaView(item));
        }
        return views;
    }

    public static double sumPrimarySpendLimitQuotaView(PrimarySpendLimitQuotaView view) {
        int parsedGraceDays = Integer.parseInt(view.graceDays());
        double parsedWeight = Double.parseDouble(view.weightText());
        int parsedPriority = Integer.parseInt(view.priorityText());
        return (double) parsedGraceDays + parsedWeight + (double) parsedPriority;
    }
}
