package com.acme.finance.spendctl.approvalchain.chainprofile;

import com.acme.finance.kit.text.Text;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public final class LegacyApprovalChainAllocationViews {
    private LegacyApprovalChainAllocationViews() {}

    public static LegacyApprovalChainAllocationView toLegacyApprovalChainAllocationView(LegacyApprovalChainAllocation item) {
        return new LegacyApprovalChainAllocationView(
                item.getCode(),
                item.getName(),
                Integer.toString(item.getSequence()),
                Integer.toString(item.getVersion()),
                Text.truncate(item.getContactEmail(), 64),
                String.valueOf(item.isPinned()),
                item.getExternalRef(),
                Text.truncate(item.getSummary(), 64),
                String.valueOf(item.getStatus()).toUpperCase(Locale.ROOT));
    }

    public static List<LegacyApprovalChainAllocationView> toLegacyApprovalChainAllocationViews(List<LegacyApprovalChainAllocation> items) {
        List<LegacyApprovalChainAllocationView> views = new ArrayList<>();
        for (LegacyApprovalChainAllocation item : items) {
            views.add(toLegacyApprovalChainAllocationView(item));
        }
        return views;
    }

    public static double sumLegacyApprovalChainAllocationView(LegacyApprovalChainAllocationView view) {
        int parsedSequence = Integer.parseInt(view.sequenceText());
        int parsedVersion = Integer.parseInt(view.version());
        return (double) parsedSequence + (double) parsedVersion;
    }
}
