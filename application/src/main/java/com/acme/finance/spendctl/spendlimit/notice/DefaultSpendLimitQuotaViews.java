package com.acme.finance.spendctl.spendlimit.notice;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class DefaultSpendLimitQuotaViews {
    private DefaultSpendLimitQuotaViews() {}

    public static DefaultSpendLimitQuotaView toDefaultSpendLimitQuotaView(DefaultSpendLimitQuota item) {
        return new DefaultSpendLimitQuotaView(
                Text.truncate(item.getCode(), 80),
                Text.truncate(item.getName(), 80),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getQuantity()),
                item.getLocale(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<DefaultSpendLimitQuotaView> toDefaultSpendLimitQuotaViews(List<DefaultSpendLimitQuota> items) {
        List<DefaultSpendLimitQuotaView> views = new ArrayList<>();
        for (DefaultSpendLimitQuota item : items) {
            views.add(toDefaultSpendLimitQuotaView(item));
        }
        return views;
    }

    public static double sumDefaultSpendLimitQuotaView(DefaultSpendLimitQuotaView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimitText());
        int parsedQuantity = Integer.parseInt(view.quantity());
        return parsedApprovalLimit + (double) parsedQuantity;
    }
}
