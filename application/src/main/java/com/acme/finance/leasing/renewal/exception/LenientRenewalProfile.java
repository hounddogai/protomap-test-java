package com.acme.finance.leasing.renewal.exception;

import com.acme.finance.kit.text.Text;

/** One lenient renewal profile, with what the planners need to act on it. */
public final class LenientRenewalProfile {
    private final String code;
    private final String label;
    private final double fxRate;
    private final int windowDays;
    private int updatedAt;
    private LenientRenewalProfileStatus status;

    public LenientRenewalProfile(
            String code,
            String label,
            double fxRate,
            int windowDays,
            int updatedAt,
            LenientRenewalProfileStatus status) {
        this.code = code;
        this.label = label;
        this.fxRate = fxRate;
        this.windowDays = windowDays;
        this.updatedAt = updatedAt;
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

    public int getWindowDays() {
        return windowDays;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public LenientRenewalProfileStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRenewalProfileStatus status) {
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

    public boolean canMoveTo(LenientRenewalProfileStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LenientRenewalProfileStatus.ACTIVE || next == LenientRenewalProfileStatus.CLOSED;
            }
            case PENDING -> {
                return next == LenientRenewalProfileStatus.SUSPENDED || next == LenientRenewalProfileStatus.CLOSED;
            }
            case ACTIVE -> {
                return next == LenientRenewalProfileStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LenientRenewalProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient renewal profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedTotal() {
        return Math.round((fxRate - (double) windowDays) * 100.0) / 100.0;
    }

    public LenientRenewalProfile copy() {
        return new LenientRenewalProfile(code, label, fxRate, windowDays, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
