package com.acme.finance.closeops.accrual.quota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingAccrualQuotaViews {
    private PendingAccrualQuotaViews() {}

    public static PendingAccrualQuotaView toPendingAccrualQuotaView(PendingAccrualQuota item) {
        return new PendingAccrualQuotaView(
                item.getCode(),
                Text.truncate(item.getLabel(), 64),
                Text.truncate(item.getTitle(), 64),
                item.getOwnerId(),
                Integer.toString(item.getSequence()),
                String.valueOf(item.isApproved()),
                String.format(Locale.ROOT, "%.2f", item.getCeiling()),
                Integer.toString(item.getCapacity()),
                String.format(Locale.ROOT, "%.2f", item.getAmount()),
                String.format(Locale.ROOT, "%.2f", item.getTaxRate()),
                item.getSegment(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingAccrualQuotaView> toPendingAccrualQuotaViews(List<PendingAccrualQuota> items) {
        List<PendingAccrualQuotaView> views = new ArrayList<>();
        for (PendingAccrualQuota item : items) {
            views.add(toPendingAccrualQuotaView(item));
        }
        return views;
    }

    public static double sumPendingAccrualQuotaView(PendingAccrualQuotaView view) {
        int parsedSequence = Integer.parseInt(view.sequence());
        double parsedCeiling = Double.parseDouble(view.ceiling());
        int parsedCapacity = Integer.parseInt(view.capacity());
        return (double) parsedSequence + parsedCeiling + (double) parsedCapacity;
    }
}
