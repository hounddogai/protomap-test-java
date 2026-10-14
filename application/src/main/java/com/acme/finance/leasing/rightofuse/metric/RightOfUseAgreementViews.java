package com.acme.finance.leasing.rightofuse.metric;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class RightOfUseAgreementViews {
    private RightOfUseAgreementViews() {}

    public static RightOfUseAgreementView toRightOfUseAgreementView(RightOfUseAgreement item) {
        return new RightOfUseAgreementView(
                Text.truncate(item.getCode(), 40),
                Text.truncate(item.getLabel(), 80),
                Text.truncate(item.getRegion(), 40),
                Integer.toString(item.getUpdatedAt()),
                Integer.toString(item.getEndsAt()),
                String.valueOf(item.isApproved()),
                Text.truncate(item.getName(), 40),
                Integer.toString(item.getCapacity()),
                Integer.toString(item.getBatchSize()),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<RightOfUseAgreementView> toRightOfUseAgreementViews(List<RightOfUseAgreement> items) {
        List<RightOfUseAgreementView> views = new ArrayList<>();
        for (RightOfUseAgreement item : items) {
            views.add(toRightOfUseAgreementView(item));
        }
        return views;
    }

    public static double sumRightOfUseAgreementView(RightOfUseAgreementView view) {
        int parsedUpdatedAt = Integer.parseInt(view.updatedAt());
        int parsedEndsAt = Integer.parseInt(view.endsAtText());
        int parsedCapacity = Integer.parseInt(view.capacityText());
        return (double) parsedUpdatedAt + (double) parsedEndsAt + (double) parsedCapacity;
    }
}
