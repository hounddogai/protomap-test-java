package com.acme.finance.cashmgmt.liquidity.variance;

import com.acme.finance.kit.text.Text;

/** One default liquidity adjustment, with what the planners need to act on it. */
public final class DefaultLiquidityAdjustment {
    private final String code;
    private final String title;
    private final String phone;
    private final String checksum;
    private final int attempts;
    private final double minimum;
    private DefaultLiquidityAdjustmentStatus status;

    public DefaultLiquidityAdjustment(
            String code,
            String title,
            String phone,
            String checksum,
            int attempts,
            double minimum,
            DefaultLiquidityAdjustmentStatus status) {
        this.code = code;
        this.title = title;
        this.phone = phone;
        this.checksum = checksum;
        this.attempts = attempts;
        this.minimum = minimum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getPhone() {
        return phone;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getAttempts() {
        return attempts;
    }

    public double getMinimum() {
        return minimum;
    }

    public DefaultLiquidityAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultLiquidityAdjustmentStatus status) {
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

    public boolean canMoveTo(DefaultLiquidityAdjustmentStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == DefaultLiquidityAdjustmentStatus.ACTIVE || next == DefaultLiquidityAdjustmentStatus.SUSPENDED;
            }
            case PENDING -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultLiquidityAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default liquidity adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "default liquidity adjustment", code);
    }

    public double adjustedLoad() {
        return Math.round(minimum * (double) attempts * 100.0) / 100.0;
    }

    public DefaultLiquidityAdjustment copy() {
        return new DefaultLiquidityAdjustment(code, title, phone, checksum, attempts, minimum, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
