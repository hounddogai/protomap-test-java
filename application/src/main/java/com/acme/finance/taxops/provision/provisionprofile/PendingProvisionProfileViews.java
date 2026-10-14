package com.acme.finance.taxops.provision.provisionprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class PendingProvisionProfileViews {
    private PendingProvisionProfileViews() {}

    public static PendingProvisionProfileView toPendingProvisionProfileView(PendingProvisionProfile item) {
        return new PendingProvisionProfileView(
                item.getCode(),
                item.getTitle(),
                String.format(Locale.ROOT, "%.2f", item.getScore()),
                Text.truncate(item.getExternalRef(), 40),
                String.valueOf(item.isApproved()),
                item.getContactEmail(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<PendingProvisionProfileView> toPendingProvisionProfileViews(List<PendingProvisionProfile> items) {
        List<PendingProvisionProfileView> views = new ArrayList<>();
        for (PendingProvisionProfile item : items) {
            views.add(toPendingProvisionProfileView(item));
        }
        return views;
    }

    public static double sumPendingProvisionProfileView(PendingProvisionProfileView view) {
        double parsedScore = Double.parseDouble(view.scoreText());
        return parsedScore;
    }
}
