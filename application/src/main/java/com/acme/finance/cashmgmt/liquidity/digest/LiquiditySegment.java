package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.text.Text;

/** A liquidity segment as the liquidity team keeps it. */
public final class LiquiditySegment {
    private final String code;
    private String name;
    private final double floorValue;
    private String checksum;
    private final String phone;
    private final int quantity;
    private final String currency;
    private LiquiditySegmentStatus status;

    public LiquiditySegment(
            String code,
            String name,
            double floorValue,
            String checksum,
            String phone,
            int quantity,
            String currency,
            LiquiditySegmentStatus status) {
        this.code = code;
        this.name = name;
        this.floorValue = floorValue;
        this.checksum = checksum;
        this.phone = phone;
        this.quantity = quantity;
        this.currency = currency;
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

    public double getFloorValue() {
        return floorValue;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getPhone() {
        return phone;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getCurrency() {
        return currency;
    }

    public LiquiditySegmentStatus getStatus() {
        return status;
    }

    public void setStatus(LiquiditySegmentStatus status) {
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

    public boolean canMoveTo(LiquiditySegmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == LiquiditySegmentStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == LiquiditySegmentStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(LiquiditySegmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity segment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netExposure() {
        return Math.round(floorValue * (double) quantity * 100.0) / 100.0;
    }

    public LiquiditySegment copy() {
        return new LiquiditySegment(code, name, floorValue, checksum, phone, quantity, currency, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
