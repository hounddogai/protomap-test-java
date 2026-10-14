package com.acme.finance.cashmgmt.pool.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PoolQuotaViews {
    private PoolQuotaViews() {}

    public static PoolQuotaView toPoolQuotaView(PoolQuota item) {
        return new PoolQuotaView(
                Text.truncate(item.getCode(), 40),
                item.getLabel(),
                item.getRegion(),
                Integer.toString(item.getPriority()),
                Integer.toString(item.getUpdatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PoolQuotaView> toPoolQuotaViews(List<PoolQuota> items) {
        List<PoolQuotaView> views = new ArrayList<>();
        for (PoolQuota item : items) {
            views.add(toPoolQuotaView(item));
        }
        return views;
    }

    public static double sumPoolQuotaView(PoolQuotaView view) {
        int parsedPriority = Integer.parseInt(view.priority());
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        return (double) parsedPriority + (double) parsedUpdatedAt;
    }
}
