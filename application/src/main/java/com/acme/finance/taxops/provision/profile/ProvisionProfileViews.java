package com.acme.finance.taxops.provision.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionProfileViews {
    private ProvisionProfileViews() {}

    public static ProvisionProfileView toProvisionProfileView(ProvisionProfile item) {
        return new ProvisionProfileView(
                item.getCode(),
                Text.truncate(item.getLabel(), 120),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                item.getNotes(),
                Text.truncate(item.getInvoiceRef(), 64),
                item.getCurrency(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionProfileView> toProvisionProfileViews(List<ProvisionProfile> items) {
        List<ProvisionProfileView> views = new ArrayList<>();
        for (ProvisionProfile item : items) {
            views.add(toProvisionProfileView(item));
        }
        return views;
    }

    public static double sumProvisionProfileView(ProvisionProfileView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        return parsedApprovalLimit;
    }
}
