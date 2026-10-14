package com.acme.finance.closeops.accrual.assignment;

import com.acme.finance.kit.text.Text;

/** A legacy accrual snapshot. Its code is unique within a tenant. */
public final class LegacyAccrualSnapshot {
    private final String code;
    private final String label;
    private final double fxRate;
    private final String reviewer;
    private final double discount;
    private LegacyAccrualSnapshotStatus status;

    public LegacyAccrualSnapshot(
            String code,
            String label,
            double fxRate,
            String reviewer,
            double discount,
            LegacyAccrualSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.reviewer = reviewer;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getDiscount() {
        return discount;
    }

    public LegacyAccrualSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyAccrualSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyAccrualSnapshotStatus next) {
        switch (status) {
            case NEW -> {
                return next == LegacyAccrualSnapshotStatus.RUNNING || next == LegacyAccrualSnapshotStatus.FAILED;
            }
            case QUEUED -> {
                return next == LegacyAccrualSnapshotStatus.RUNNING || next == LegacyAccrualSnapshotStatus.FAILED;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == LegacyAccrualSnapshotStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LegacyAccrualSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy accrual snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedLoad() {
        return Math.round((discount - fxRate) * 100.0) / 100.0;
    }

    public LegacyAccrualSnapshot copy() {
        return new LegacyAccrualSnapshot(code, label, fxRate, reviewer, discount, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
