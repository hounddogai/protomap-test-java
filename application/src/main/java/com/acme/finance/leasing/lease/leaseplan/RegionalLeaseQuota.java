package com.acme.finance.leasing.lease.leaseplan;

import com.acme.finance.kit.text.Text;

/** A regional lease quota. Its code is unique within a tenant. */
public final class RegionalLeaseQuota {
    private final String code;
    private final String label;
    private final String category;
    private final int valueDate;
    private final String channel;
    private final boolean visible;
    private final int durationMinutes;
    private final String currency;
    private final int quantity;
    private RegionalLeaseQuotaStatus status;

    public RegionalLeaseQuota(
            String code,
            String label,
            String category,
            int valueDate,
            String channel,
            boolean visible,
            int durationMinutes,
            String currency,
            int quantity,
            RegionalLeaseQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.category = category;
        this.valueDate = valueDate;
        this.channel = channel;
        this.visible = visible;
        this.durationMinutes = durationMinutes;
        this.currency = currency;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCategory() {
        return category;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getChannel() {
        return channel;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getCurrency() {
        return currency;
    }

    public int getQuantity() {
        return quantity;
    }

    public RegionalLeaseQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalLeaseQuotaStatus status) {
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

    public boolean canMoveTo(RegionalLeaseQuotaStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == RegionalLeaseQuotaStatus.IN_PROGRESS || next == RegionalLeaseQuotaStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == RegionalLeaseQuotaStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RegionalLeaseQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional lease quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) valueDate + (double) quantity) * 100.0) / 100.0;
    }

    public RegionalLeaseQuota copy() {
        return new RegionalLeaseQuota(
                code,
                label,
                category,
                valueDate,
                channel,
                visible,
                durationMinutes,
                currency,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
