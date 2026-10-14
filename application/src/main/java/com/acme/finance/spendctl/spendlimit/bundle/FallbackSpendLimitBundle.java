package com.acme.finance.spendctl.spendlimit.bundle;

import com.acme.finance.kit.text.Text;

/** A fallback spend limit bundle as the spend limit team keeps it. */
public final class FallbackSpendLimitBundle {
    private final String code;
    private final String label;
    private final int durationMinutes;
    private final double ratio;
    private final int tenorDays;
    private int version;
    private final double interestRate;
    private FallbackSpendLimitBundleStatus status;

    public FallbackSpendLimitBundle(
            String code,
            String label,
            int durationMinutes,
            double ratio,
            int tenorDays,
            int version,
            double interestRate,
            FallbackSpendLimitBundleStatus status) {
        this.code = code;
        this.label = label;
        this.durationMinutes = durationMinutes;
        this.ratio = ratio;
        this.tenorDays = tenorDays;
        this.version = version;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getRatio() {
        return ratio;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public FallbackSpendLimitBundleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackSpendLimitBundleStatus status) {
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

    public boolean canMoveTo(FallbackSpendLimitBundleStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == FallbackSpendLimitBundleStatus.STOPPED;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == FallbackSpendLimitBundleStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(FallbackSpendLimitBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback spend limit bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String displayLabel() {
        return String.format("%s %s", "fallback spend limit bundle", code);
    }

    public double netLoad() {
        return Math.round(((double) version + (double) tenorDays) * 100.0) / 100.0;
    }

    public FallbackSpendLimitBundle copy() {
        return new FallbackSpendLimitBundle(
                code,
                label,
                durationMinutes,
                ratio,
                tenorDays,
                version,
                interestRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
