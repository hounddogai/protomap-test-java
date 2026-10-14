package com.acme.finance.cashmgmt.liquidity.profile;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity preference and its current status. */
public final class LiquidityPreference {
    private final String code;
    private String name;
    private String ownerId;
    private String entityCode;
    private final int quantity;
    private LiquidityPreferenceStatus status;

    public LiquidityPreference(
            String code,
            String name,
            String ownerId,
            String entityCode,
            int quantity,
            LiquidityPreferenceStatus status) {
        this.code = code;
        this.name = name;
        this.ownerId = ownerId;
        this.entityCode = entityCode;
        this.quantity = quantity;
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

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public LiquidityPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityPreferenceStatus status) {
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

    public boolean canMoveTo(LiquidityPreferenceStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == LiquidityPreferenceStatus.RUNNING || next == LiquidityPreferenceStatus.FAILED;
            }
            case RUNNING -> {
                return next == LiquidityPreferenceStatus.DONE || next == LiquidityPreferenceStatus.FAILED;
            }
            case DONE -> {
                return next == LiquidityPreferenceStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "liquidity preference", code);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public LiquidityPreference copy() {
        return new LiquidityPreference(code, name, ownerId, entityCode, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
