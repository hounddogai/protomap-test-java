package com.acme.finance.closeops.elimination.notice;

public final class EliminationNotices {
    private EliminationNotices() {}

    /** Starts a elimination notice in status open. */
    public static EliminationNotice newEliminationNotice(String code, String label) {
        return new EliminationNotice(code, label, 0.0, 0.0, 0.0, EliminationNoticeStatus.OPEN);
    }
}
