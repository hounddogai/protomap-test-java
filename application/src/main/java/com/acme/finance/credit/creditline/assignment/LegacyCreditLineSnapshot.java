package com.acme.finance.credit.creditline.assignment;

import com.acme.finance.kit.text.Text;

/** A legacy credit line snapshot as the credit line team keeps it. */
public final class LegacyCreditLineSnapshot {
    private final String code;
    private final String label;
    private final double floorValue;
    private final String unit;
    private final String timezone;
    private final String title;
    private final double interestRate;
    private final int attempts;
    private final double fxRate;
    private int expiresAt;
    private final int retries;
    private LegacyCreditLineSnapshotStatus status;

    public LegacyCreditLineSnapshot(
            String code,
            String label,
            double floorValue,
            String unit,
            String timezone,
            String title,
            double interestRate,
            int attempts,
            double fxRate,
            int expiresAt,
            int retries,
            LegacyCreditLineSnapshotStatus status) {
        this.code = code;
        this.label = label;
        this.floorValue = floorValue;
        this.unit = unit;
        this.timezone = timezone;
        this.title = title;
        this.interestRate = interestRate;
        this.attempts = attempts;
        this.fxRate = fxRate;
        this.expiresAt = expiresAt;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public String getUnit() {
        return unit;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getTitle() {
        return title;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getRetries() {
        return retries;
    }

    public LegacyCreditLineSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyCreditLineSnapshotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyCreditLineSnapshotStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LegacyCreditLineSnapshotStatus.GRANTED || next == LegacyCreditLineSnapshotStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == LegacyCreditLineSnapshotStatus.REVOKED || next == LegacyCreditLineSnapshotStatus.EXPIRED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LegacyCreditLineSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy credit line snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveExposure() {
        return Math.round((double) expiresAt * (double) retries * 100.0) / 100.0;
    }

    public LegacyCreditLineSnapshot copy() {
        return new LegacyCreditLineSnapshot(
                code,
                label,
                floorValue,
                unit,
                timezone,
                title,
                interestRate,
                attempts,
                fxRate,
                expiresAt,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
