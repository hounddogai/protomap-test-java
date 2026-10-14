package com.acme.finance.revrec.billing.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingQuotaViews {
    private BillingQuotaViews() {}

    public static BillingQuotaView toBillingQuotaView(BillingQuota item) {
        return new BillingQuotaView(
                Text.truncate(item.getCode(), 64),
                Text.truncate(item.getTitle(), 80),
                Integer.toString(item.getVersion()),
                item.getReviewer(),
                Integer.toString(item.getRevision()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingQuotaView> toBillingQuotaViews(List<BillingQuota> items) {
        List<BillingQuotaView> views = new ArrayList<>();
        for (BillingQuota item : items) {
            views.add(toBillingQuotaView(item));
        }
        return views;
    }

    public static double sumBillingQuotaView(BillingQuotaView view) {
        int parsedVersion = Integer.parseInt(view.version());
        int parsedRevision = Integer.parseInt(view.revision());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return (double) parsedVersion + (double) parsedRevision + (double) parsedCreatedAt;
    }
}
