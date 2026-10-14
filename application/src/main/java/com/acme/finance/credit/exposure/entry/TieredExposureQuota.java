package com.acme.finance.credit.exposure.entry;

import com.acme.finance.kit.text.Text;

/** One tiered exposure quota, with what the planners need to act on it. */
public final class TieredExposureQuota {
    private final String code;
    private final String label;
    private final String description;
    private final int quantity;
    private int endsAt;
    private final double fxRate;
    private final String name;
    private TieredExposureQuotaStatus status;

    public TieredExposureQuota(
            String code,
            String label,
            String description,
            int quantity,
            int endsAt,
            double fxRate,
            String name,
            TieredExposureQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.description = description;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.fxRate = fxRate;
        this.name = name;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getDescription() {
        return description;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getName() {
        return name;
    }

    public TieredExposureQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(TieredExposureQuotaStatus status) {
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

    public boolean canMoveTo(TieredExposureQuotaStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TieredExposureQuotaStatus.RUNNING || next == TieredExposureQuotaStatus.DONE;
            }
            case RUNNING -> {
                return next == TieredExposureQuotaStatus.DONE || next == TieredExposureQuotaStatus.FAILED;
            }
            case DONE -> {
                return next == TieredExposureQuotaStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredExposureQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered exposure quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedLoad() {
        return Math.round(((double) endsAt - (double) quantity) * 100.0) / 100.0;
    }

    public TieredExposureQuota copy() {
        return new TieredExposureQuota(code, label, description, quantity, endsAt, fxRate, name, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
