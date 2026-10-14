package com.acme.finance.taxops.provision.request;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class ProvisionRequestViews {
    private ProvisionRequestViews() {}

    public static ProvisionRequestView toProvisionRequestView(ProvisionRequest item) {
        return new ProvisionRequestView(
                item.getCode(),
                item.getLabel(),
                String.format(Locale.ROOT, "%.2f", item.getApprovalLimit()),
                Integer.toString(item.getStartsAt()),
                Text.truncate(item.getFiscalPeriod(), 64),
                item.getDescription(),
                Text.truncate(item.getOwnerId(), 40),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<ProvisionRequestView> toProvisionRequestViews(List<ProvisionRequest> items) {
        List<ProvisionRequestView> views = new ArrayList<>();
        for (ProvisionRequest item : items) {
            views.add(toProvisionRequestView(item));
        }
        return views;
    }

    public static double sumProvisionRequestView(ProvisionRequestView view) {
        double parsedApprovalLimit = Double.parseDouble(view.approvalLimit());
        int parsedStartsAt = Integer.parseInt(view.startsAt());
        return parsedApprovalLimit + (double) parsedStartsAt;
    }
}
