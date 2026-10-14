package com.acme.finance.taxops.provision.provisionprofile;

public final class ProvisionNotices {
    private ProvisionNotices() {}

    /** Starts a provision notice in status open. */
    public static ProvisionNotice newProvisionNotice(String code, String label) {
        return new ProvisionNotice(code, label, 0, 0.0, 0, false, ProvisionNoticeStatus.OPEN);
    }
}
