package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;

/** A legacy reconciliation variance. Its code is unique within a tenant. */
public final class LegacyReconciliationVariance {
    private final String code;
    private final String label;
    private int version;
    private final String checksum;
    private final String reviewer;
    private final int retries;
    private final boolean pinned;
    private LegacyReconciliationVarianceStatus status;

    public LegacyReconciliationVariance(
            String code,
            String label,
            int version,
            String checksum,
            String reviewer,
            int retries,
            boolean pinned,
            LegacyReconciliationVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.version = version;
        this.checksum = checksum;
        this.reviewer = reviewer;
        this.retries = retries;
        this.pinned = pinned;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getRetries() {
        return retries;
    }

    public boolean isPinned() {
        return pinned;
    }

    public LegacyReconciliationVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyReconciliationVarianceStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyReconciliationVarianceStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LegacyReconciliationVarianceStatus.READY || next == LegacyReconciliationVarianceStatus.STOPPED;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == LegacyReconciliationVarianceStatus.DRAINING;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyReconciliationVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy reconciliation variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "legacy reconciliation variance", code);
    }

    public double weightedLoad() {
        return Math.round(((double) retries + (double) version) * 100.0) / 100.0;
    }

    public LegacyReconciliationVariance copy() {
        return new LegacyReconciliationVariance(code, label, version, checksum, reviewer, retries, pinned, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
