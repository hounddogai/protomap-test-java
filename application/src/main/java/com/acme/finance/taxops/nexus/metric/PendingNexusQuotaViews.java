package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingNexusQuotaViews {
    private PendingNexusQuotaViews() {}

    public static PendingNexusQuotaView toPendingNexusQuotaView(PendingNexusQuota item) {
        return new PendingNexusQuotaView(
                Text.truncate(item.getCode(), 64),
                item.getName(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getVersion()),
                String.format(Locale.ROOT, "%.2f", item.getInterestRate()),
                Integer.toString(item.getValueDate()),
                item.getOwnerId(),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingNexusQuotaView> toPendingNexusQuotaViews(List<PendingNexusQuota> items) {
        List<PendingNexusQuotaView> views = new ArrayList<>();
        for (PendingNexusQuota item : items) {
            views.add(toPendingNexusQuotaView(item));
        }
        return views;
    }

    public static double sumPendingNexusQuotaView(PendingNexusQuotaView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        int parsedVersion = Integer.parseInt(view.versionText());
        return parsedApprovalLimit + (double) parsedCreatedAt + (double) parsedVersion;
    }
}
