package com.acme.finance.revrec.billing.group;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class BillingExceptionViews {
    private BillingExceptionViews() {}

    public static BillingExceptionView toBillingExceptionView(BillingException item) {
        return new BillingExceptionView(
                item.getCode(),
                item.getTitle(),
                Text.truncate(item.getInvoiceRef(), 80),
                String.format(Locale.ROOT, "%.2f", item.getPrincipal()),
                Integer.toString(item.getCreatedAt()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<BillingExceptionView> toBillingExceptionViews(List<BillingException> items) {
        List<BillingExceptionView> views = new ArrayList<>();
        for (BillingException item : items) {
            views.add(toBillingExceptionView(item));
        }
        return views;
    }

    public static double sumBillingExceptionView(BillingExceptionView view) {
        double parsedPrincipal = Double.parseDouble(view.principalText());
        int parsedCreatedAt = Integer.parseInt(view.createdAt());
        return parsedPrincipal + (double) parsedCreatedAt;
    }
}
