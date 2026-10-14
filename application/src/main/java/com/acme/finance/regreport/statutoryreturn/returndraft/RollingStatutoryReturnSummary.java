package com.acme.finance.regreport.statutoryreturn.returndraft;

import com.acme.finance.kit.text.Text;

/** A rolling statutory return summary as the statutory return team keeps it. */
public final class RollingStatutoryReturnSummary {
    private final String code;
    private final String name;
    private final double exposure;
    private final double minimum;
    private final double weight;
    private final boolean pinned;
    private int expiresAt;
    private RollingStatutoryReturnSummaryStatus status;

    public RollingStatutoryReturnSummary(
            String code,
            String name,
            double exposure,
            double minimum,
            double weight,
            boolean pinned,
            int expiresAt,
            RollingStatutoryReturnSummaryStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.minimum = minimum;
        this.weight = weight;
        this.pinned = pinned;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getExposure() {
        return exposure;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getWeight() {
        return weight;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public RollingStatutoryReturnSummaryStatus getStatus() {
        return status;
    }

    public void setStatus(RollingStatutoryReturnSummaryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingStatutoryReturnSummaryStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == RollingStatutoryReturnSummaryStatus.REJECTED;
            }
            case APPROVED -> {
                return next == RollingStatutoryReturnSummaryStatus.REJECTED;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingStatutoryReturnSummaryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling statutory return summary %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "rolling statutory return summary", code);
    }

    public double adjustedValue() {
        return Math.round(minimum * (double) expiresAt * 100.0) / 100.0;
    }

    public RollingStatutoryReturnSummary copy() {
        return new RollingStatutoryReturnSummary(code, name, exposure, minimum, weight, pinned, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
