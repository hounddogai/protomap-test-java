package com.acme.finance.revrec.contract.profile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class GlobalContractQuotaViews {
    private GlobalContractQuotaViews() {}

    public static GlobalContractQuotaView toGlobalContractQuotaView(GlobalContractQuota item) {
        return new GlobalContractQuotaView(
                item.getCode(),
                item.getLabel(),
                String.valueOf(item.isApproved()),
                item.getCountry(),
                Integer.toString(item.getBookingDate()),
                Integer.toString(item.getVersion()),
                item.getTimezone(),
                Text.truncate(item.getReviewer(), 80),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<GlobalContractQuotaView> toGlobalContractQuotaViews(List<GlobalContractQuota> items) {
        List<GlobalContractQuotaView> views = new ArrayList<>();
        for (GlobalContractQuota item : items) {
            views.add(toGlobalContractQuotaView(item));
        }
        return views;
    }

    public static double sumGlobalContractQuotaView(GlobalContractQuotaView view) {
        int parsedBookingDate = Integer.parseInt(view.bookingDateText());
        int parsedVersion = Integer.parseInt(view.versionText());
        return (double) parsedBookingDate + (double) parsedVersion;
    }
}
