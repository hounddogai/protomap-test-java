package com.acme.finance.leasing.renewal.summary;

import com.acme.finance.kit.text.Text;

/** A legacy renewal cycle. Its code is unique within a tenant. */
public final class LegacyRenewalCycle {
    private String code;
    private final String label;
    private int tenorDays;
    private final int attempts;
    private int version;
    private LegacyRenewalCycleStatus status;

    public LegacyRenewalCycle(
            String code,
            String label,
            int tenorDays,
            int attempts,
            int version,
            LegacyRenewalCycleStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.attempts = attempts;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public int getAttempts() {
        return attempts;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public LegacyRenewalCycleStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyRenewalCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LegacyRenewalCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case PENDING, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == LegacyRenewalCycleStatus.SUSPENDED || next == LegacyRenewalCycleStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == LegacyRenewalCycleStatus.SUSPENDED || next == LegacyRenewalCycleStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == LegacyRenewalCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LegacyRenewalCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy renewal cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double adjustedTotal() {
        return Math.round(((double) tenorDays + (double) version) * 100.0) / 100.0;
    }

    public LegacyRenewalCycle copy() {
        return new LegacyRenewalCycle(code, label, tenorDays, attempts, version, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
