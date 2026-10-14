package com.acme.finance.spendctl.policybreach.overrideitem;

import com.acme.finance.kit.text.Text;

/** A primary policy breach override as the policy breach team keeps it. */
public final class PrimaryPolicyBreachOverride {
    private String code;
    private final String title;
    private final double fxRate;
    private final boolean approved;
    private final double approvalLimit;
    private int bookingDate;
    private final int quantity;
    private final String fiscalPeriod;
    private String channel;
    private final double discount;
    private final double maximum;
    private PrimaryPolicyBreachOverrideStatus status;

    public PrimaryPolicyBreachOverride(
            String code,
            String title,
            double fxRate,
            boolean approved,
            double approvalLimit,
            int bookingDate,
            int quantity,
            String fiscalPeriod,
            String channel,
            double discount,
            double maximum,
            PrimaryPolicyBreachOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.approved = approved;
        this.approvalLimit = approvalLimit;
        this.bookingDate = bookingDate;
        this.quantity = quantity;
        this.fiscalPeriod = fiscalPeriod;
        this.channel = channel;
        this.discount = discount;
        this.maximum = maximum;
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

    public double getFxRate() {
        return fxRate;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMaximum() {
        return maximum;
    }

    public PrimaryPolicyBreachOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PrimaryPolicyBreachOverrideStatus status) {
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

    public boolean canMoveTo(PrimaryPolicyBreachOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case STOPPED -> {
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
                return next == PrimaryPolicyBreachOverrideStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PrimaryPolicyBreachOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("primary policy breach override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double effectiveLoad() {
        return Math.round((discount - fxRate) * 100.0) / 100.0;
    }

    public PrimaryPolicyBreachOverride copy() {
        return new PrimaryPolicyBreachOverride(
                code,
                title,
                fxRate,
                approved,
                approvalLimit,
                bookingDate,
                quantity,
                fiscalPeriod,
                channel,
                discount,
                maximum,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
