package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalProvisionWindowViews {
    private GlobalProvisionWindowViews() {}

    public static GlobalProvisionWindowView toGlobalProvisionWindowView(GlobalProvisionWindow item) {
        return new GlobalProvisionWindowView(
                item.getCode(),
                Text.truncate(item.getName(), 120),
                Text.truncate(item.getInvoiceRef(), 40),
                String.valueOf(item.isActive()),
                String.format(Locale.ROOT, "%.2f", item.getMargin()),
                String.valueOf(item.isApproved()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalProvisionWindowView> toGlobalProvisionWindowViews(List<GlobalProvisionWindow> items) {
        List<GlobalProvisionWindowView> views = new ArrayList<>();
        for (GlobalProvisionWindow item : items) {
            views.add(toGlobalProvisionWindowView(item));
        }
        return views;
    }

    public static double sumGlobalProvisionWindowView(GlobalProvisionWindowView view) {
        double parsedMargin = Double.parseDouble(view.marginText());
        return parsedMargin;
    }
}
