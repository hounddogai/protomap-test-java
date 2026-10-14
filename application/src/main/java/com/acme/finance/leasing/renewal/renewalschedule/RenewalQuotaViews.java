package com.acme.finance.leasing.renewal.renewalschedule;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RenewalQuotaViews {
    private RenewalQuotaViews() {}

    public static RenewalQuotaView toRenewalQuotaView(RenewalQuota item) {
        return new RenewalQuotaView(
                item.getCode(),
                item.getTitle(),
                Integer.toString(item.getExpiresAt()),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCreatedAt()),
                item.getLocale(),
                Text.truncate(item.getGlAccount(), 64),
                item.getPhone(),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getRetries()),
                Integer.toString(item.getVersion()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RenewalQuotaView> toRenewalQuotaViews(List<RenewalQuota> items) {
        List<RenewalQuotaView> views = new ArrayList<>();
        for (RenewalQuota item : items) {
            views.add(toRenewalQuotaView(item));
        }
        return views;
    }

    public static double sumRenewalQuotaView(RenewalQuotaView view) {
        int parsedExpiresAt = Integer.parseInt(view.expiresAt());
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedExpiresAt + parsedApprovalLimit + (double) parsedCreatedAt;
    }
}
