package com.acme.finance.cashmgmt.liquidity.tier;

import com.acme.finance.kit.text.Text;

/** A pending liquidity agreement. Its code is unique within a tenant. */
public final class PendingLiquidityAgreement {
    private String code;
    private String title;
    private final double exposure;
    private final double ratio;
    private final String channel;
    private final int capacity;
    private final String checksum;
    private final String phone;
    private final int retries;
    private final double discount;
    private PendingLiquidityAgreementStatus status;

    public PendingLiquidityAgreement(
            String code,
            String title,
            double exposure,
            double ratio,
            String channel,
            int capacity,
            String checksum,
            String phone,
            int retries,
            double discount,
            PendingLiquidityAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.ratio = ratio;
        this.channel = channel;
        this.capacity = capacity;
        this.checksum = checksum;
        this.phone = phone;
        this.retries = retries;
        this.discount = discount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getExposure() {
        return exposure;
    }

    public double getRatio() {
        return ratio;
    }

    public String getChannel() {
        return channel;
    }

    public int getCapacity() {
        return capacity;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getPhone() {
        return phone;
    }

    public int getRetries() {
        return retries;
    }

    public double getDiscount() {
        return discount;
    }

    public PendingLiquidityAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(PendingLiquidityAgreementStatus status) {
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

    public boolean canMoveTo(PendingLiquidityAgreementStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW, RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == PendingLiquidityAgreementStatus.RESOLVED || next == PendingLiquidityAgreementStatus.ARCHIVED;
            }
            case RESOLVED -> {
                return next == PendingLiquidityAgreementStatus.REOPENED;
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

    public void moveTo(PendingLiquidityAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending liquidity agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedExposure() {
        return Math.round((ratio + (double) capacity) * 100.0) / 100.0;
    }

    public PendingLiquidityAgreement copy() {
        return new PendingLiquidityAgreement(
                code,
                title,
                exposure,
                ratio,
                channel,
                capacity,
                checksum,
                phone,
                retries,
                discount,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
