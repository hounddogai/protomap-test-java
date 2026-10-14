package com.acme.finance.taxops.withholding.slot;

import com.acme.finance.kit.text.Text;

/** A withholding estimate as the withholding team keeps it. */
public final class WithholdingEstimate {
    private String code;
    private String name;
    private final int capacity;
    private final boolean visible;
    private final int durationMinutes;
    private final double exposure;
    private final int graceDays;
    private final int retries;
    private final double amount;
    private final int limit;
    private WithholdingEstimateStatus status;

    public WithholdingEstimate(
            String code,
            String name,
            int capacity,
            boolean visible,
            int durationMinutes,
            double exposure,
            int graceDays,
            int retries,
            double amount,
            int limit,
            WithholdingEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.visible = visible;
        this.durationMinutes = durationMinutes;
        this.exposure = exposure;
        this.graceDays = graceDays;
        this.retries = retries;
        this.amount = amount;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getExposure() {
        return exposure;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getRetries() {
        return retries;
    }

    public double getAmount() {
        return amount;
    }

    public int getLimit() {
        return limit;
    }

    public WithholdingEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingEstimateStatus status) {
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

    public boolean canMoveTo(WithholdingEstimateStatus next) {
        switch (status) {
            case IDLE -> {
                return next == WithholdingEstimateStatus.WARMING || next == WithholdingEstimateStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case READY, STOPPED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(WithholdingEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round(exposure * (double) durationMinutes * 100.0) / 100.0;
    }

    public WithholdingEstimate copy() {
        return new WithholdingEstimate(
                code,
                name,
                capacity,
                visible,
                durationMinutes,
                exposure,
                graceDays,
                retries,
                amount,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
