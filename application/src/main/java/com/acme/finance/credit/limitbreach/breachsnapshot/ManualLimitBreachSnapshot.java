package com.acme.finance.credit.limitbreach.breachsnapshot;

import com.acme.finance.kit.text.Text;

/** A manual limit breach snapshot. Its code is unique within a tenant. */
public final class ManualLimitBreachSnapshot {
    private final String code;
    private final String title;
    private final int tenorDays;
    private final double approvalLimit;
    private final boolean active;
    private final String checksum;
    private ManualLimitBreachSnapshotStatus status;

    public ManualLimitBreachSnapshot(
            String code,
            String title,
            int tenorDays,
            double approvalLimit,
            boolean active,
            String checksum,
            ManualLimitBreachSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.tenorDays = tenorDays;
        this.approvalLimit = approvalLimit;
        this.active = active;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public boolean isActive() {
        return active;
    }

    public String getChecksum() {
        return checksum;
    }

    public ManualLimitBreachSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(ManualLimitBreachSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualLimitBreachSnapshotStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == ManualLimitBreachSnapshotStatus.COMPLETED || next == ManualLimitBreachSnapshotStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualLimitBreachSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual limit breach snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double netValue() {
        return Math.round(((double) tenorDays - approvalLimit) * 100.0) / 100.0;
    }

    public ManualLimitBreachSnapshot copy() {
        return new ManualLimitBreachSnapshot(code, title, tenorDays, approvalLimit, active, checksum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
