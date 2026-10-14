package com.acme.finance.revrec.billing.allocation;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingAllocationViews {
    private BillingAllocationViews() {}

    public static BillingAllocationView toBillingAllocationView(BillingAllocation item) {
        return new BillingAllocationView(
                Text.truncate(item.getCode(), 40),
                item.getTitle(),
                item.getCountry(),
                item.getEntityCode(),
                item.getOwnerId(),
                item.getContactEmail(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingAllocationView> toBillingAllocationViews(List<BillingAllocation> items) {
        List<BillingAllocationView> views = new ArrayList<>();
        for (BillingAllocation item : items) {
            views.add(toBillingAllocationView(item));
        }
        return views;
    }

    public static double sumBillingAllocationView(BillingAllocationView view) {
        double parsedScore = Double.parseDouble(view.score());
        return parsedScore;
    }
}
