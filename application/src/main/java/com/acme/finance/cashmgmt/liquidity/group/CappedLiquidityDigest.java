package com.acme.finance.cashmgmt.liquidity.group;

import com.acme.finance.kit.text.Text;

/** A capped liquidity digest. Its code is unique within a tenant. */
public final class CappedLiquidityDigest {
    private final String code;
    private final String title;
    private final String glAccount;
    private final int quantity;
    private int endsAt;
    private final String timezone;
    private final String summary;
    private final double floorValue;
    private final double margin;
    private final int expiresAt;
    private CappedLiquidityDigestStatus status;

    public CappedLiquidityDigest(
            String code,
            String title,
            String glAccount,
            int quantity,
            int endsAt,
            String timezone,
            String summary,
            double floorValue,
            double margin,
            int expiresAt,
            CappedLiquidityDigestStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.quantity = quantity;
        this.endsAt = endsAt;
        this.timezone = timezone;
        this.summary = summary;
        this.floorValue = floorValue;
        this.margin = margin;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getGlAccount() {
        return glAccount;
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

    public String getTimezone() {
        return timezone;
    }

    public String getSummary() {
        return summary;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getMargin() {
        return margin;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public CappedLiquidityDigestStatus getStatus() {
        return status;
    }

    public void setStatus(CappedLiquidityDigestStatus status) {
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

    public boolean canMoveTo(CappedLiquidityDigestStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, READY -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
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

    public void moveTo(CappedLiquidityDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped liquidity digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double adjustedValue() {
        return Math.round(((double) quantity + margin) * 100.0) / 100.0;
    }

    public CappedLiquidityDigest copy() {
        return new CappedLiquidityDigest(
                code,
                title,
                glAccount,
                quantity,
                endsAt,
                timezone,
                summary,
                floorValue,
                margin,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
