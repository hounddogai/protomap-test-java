package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity audit and its current status. */
public final class LiquidityAudit {
    private final String code;
    private final String label;
    private final String timezone;
    private final String entityCode;
    private final int valueDate;
    private final String phone;
    private final int windowDays;
    private final String counterparty;
    private final String costCenter;
    private final int quantity;
    private LiquidityAuditStatus status;

    public LiquidityAudit(
            String code,
            String label,
            String timezone,
            String entityCode,
            int valueDate,
            String phone,
            int windowDays,
            String counterparty,
            String costCenter,
            int quantity,
            LiquidityAuditStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.entityCode = entityCode;
        this.valueDate = valueDate;
        this.phone = phone;
        this.windowDays = windowDays;
        this.counterparty = counterparty;
        this.costCenter = costCenter;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getPhone() {
        return phone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getQuantity() {
        return quantity;
    }

    public LiquidityAuditStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityAuditStatus next) {
        switch (status) {
            case OPEN -> {
                return next == LiquidityAuditStatus.REOPENED || next == LiquidityAuditStatus.ARCHIVED;
            }
            case IN_REVIEW -> {
                return next == LiquidityAuditStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "liquidity audit", code);
    }

    public double projectedVolume() {
        return Math.round((double) valueDate * (double) windowDays * 100.0) / 100.0;
    }

    public LiquidityAudit copy() {
        return new LiquidityAudit(
                code,
                label,
                timezone,
                entityCode,
                valueDate,
                phone,
                windowDays,
                counterparty,
                costCenter,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
