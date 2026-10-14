package com.acme.finance.cashmgmt.liquidity.budget;

import com.acme.finance.kit.text.Text;

/** A liquidity schedule. Its code is unique within a tenant. */
public final class LiquiditySchedule {
    private final String code;
    private String name;
    private final int quantity;
    private int version;
    private final String externalRef;
    private LiquidityScheduleStatus status;

    public LiquiditySchedule(
            String code,
            String name,
            int quantity,
            int version,
            String externalRef,
            LiquidityScheduleStatus status) {
        this.code = code;
        this.name = name;
        this.quantity = quantity;
        this.version = version;
        this.externalRef = externalRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public LiquidityScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityScheduleStatus status) {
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

    public boolean canMoveTo(LiquidityScheduleStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LiquidityScheduleStatus.REVOKED || next == LiquidityScheduleStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LiquidityScheduleStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "liquidity schedule", code);
    }

    public double effectiveLoad() {
        return Math.round(((double) quantity - (double) version) * 100.0) / 100.0;
    }

    public LiquiditySchedule copy() {
        return new LiquiditySchedule(code, name, quantity, version, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
