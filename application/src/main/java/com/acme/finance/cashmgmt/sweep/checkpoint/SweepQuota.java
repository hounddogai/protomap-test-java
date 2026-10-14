package com.acme.finance.cashmgmt.sweep.checkpoint;

import com.acme.finance.kit.text.Text;

/** The record of a sweep quota and its current status. */
public final class SweepQuota {
    private String code;
    private String label;
    private int quantity;
    private final double ceiling;
    private final String country;
    private final String timezone;
    private final double fxRate;
    private int updatedAt;
    private final double rate;
    private final boolean pinned;
    private SweepQuotaStatus status;

    public SweepQuota(
            String code,
            String label,
            int quantity,
            double ceiling,
            String country,
            String timezone,
            double fxRate,
            int updatedAt,
            double rate,
            boolean pinned,
            SweepQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.quantity = quantity;
        this.ceiling = ceiling;
        this.country = country;
        this.timezone = timezone;
        this.fxRate = fxRate;
        this.updatedAt = updatedAt;
        this.rate = rate;
        this.pinned = pinned;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getCountry() {
        return country;
    }

    public String getTimezone() {
        return timezone;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getRate() {
        return rate;
    }

    public boolean isPinned() {
        return pinned;
    }

    public SweepQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(SweepQuotaStatus status) {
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

    public boolean canMoveTo(SweepQuotaStatus next) {
        switch (status) {
            case NEW -> {
                return next == SweepQuotaStatus.RUNNING || next == SweepQuotaStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SweepQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("sweep quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedTotal() {
        return Math.round(fxRate * rate * 100.0) / 100.0;
    }

    public SweepQuota copy() {
        return new SweepQuota(
                code,
                label,
                quantity,
                ceiling,
                country,
                timezone,
                fxRate,
                updatedAt,
                rate,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
