package com.acme.finance.cashmgmt.liquidity.liquiditymilestone;

import com.acme.finance.kit.text.Text;

/** The record of a pending liquidity policy and its current status. */
public final class PendingLiquidityPolicy {
    private final String code;
    private final String name;
    private final int tenorDays;
    private final double rate;
    private final double exposure;
    private final String title;
    private final String checksum;
    private final double discount;
    private PendingLiquidityPolicyStatus status;

    public PendingLiquidityPolicy(
            String code,
            String name,
            int tenorDays,
            double rate,
            double exposure,
            String title,
            String checksum,
            double discount,
            PendingLiquidityPolicyStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.rate = rate;
        this.exposure = exposure;
        this.title = title;
        this.checksum = checksum;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getRate() {
        return rate;
    }

    public double getExposure() {
        return exposure;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getDiscount() {
        return discount;
    }

    public PendingLiquidityPolicyStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLiquidityPolicyStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingLiquidityPolicyStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PendingLiquidityPolicyStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending liquidity policy %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "pending liquidity policy", code);
    }

    public double netValue() {
        return Math.round((discount + (double) tenorDays) * 100.0) / 100.0;
    }

    public PendingLiquidityPolicy copy() {
        return new PendingLiquidityPolicy(code, name, tenorDays, rate, exposure, title, checksum, discount, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
