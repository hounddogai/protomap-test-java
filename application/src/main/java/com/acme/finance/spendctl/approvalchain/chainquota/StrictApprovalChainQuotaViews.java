package com.acme.finance.spendctl.approvalchain.chainquota;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class StrictApprovalChainQuotaViews {
    private StrictApprovalChainQuotaViews() {}

    public static StrictApprovalChainQuotaView toStrictApprovalChainQuotaView(StrictApprovalChainQuota item) {
        return new StrictApprovalChainQuotaView(
                item.getCode(),
                Text.truncate(item.getTitle(), 40),
                Integer.toString(item.getCapacity()),
                String.valueOf(item.isPinned()),
                Integer.toString(item.getVersion()),
                Integer.toString(item.getValueDate()),
                item.getOwnerId(),
                Integer.toString(item.getRevision()),
                item.getPhone(),
                item.getTimezone(),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<StrictApprovalChainQuotaView> toStrictApprovalChainQuotaViews(List<StrictApprovalChainQuota> items) {
        List<StrictApprovalChainQuotaView> views = new ArrayList<>();
        for (StrictApprovalChainQuota item : items) {
            views.add(toStrictApprovalChainQuotaView(item));
        }
        return views;
    }

    public static double sumStrictApprovalChainQuotaView(StrictApprovalChainQuotaView view) {
        int parsedCapacity = Integer.parseInt(view.capacity());
        int parsedVersion = Integer.parseInt(view.version());
        int parsedValueDate = Integer.parseInt(view.valueDateText());
        return (double) parsedCapacity + (double) parsedVersion + (double) parsedValueDate;
    }
}
