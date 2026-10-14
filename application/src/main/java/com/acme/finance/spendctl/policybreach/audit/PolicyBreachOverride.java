package com.acme.finance.spendctl.policybreach.audit;

import com.acme.finance.kit.text.Text;

/** A policy breach override. Its code is unique within a tenant. */
public final class PolicyBreachOverride {
    private final String code;
    private final String title;
    private final String checksum;
    private final double rate;
    private final int bookingDate;
    private final double discount;
    private final double margin;
    private final String reviewer;
    private int updatedAt;
    private final int expiresAt;
    private PolicyBreachOverrideStatus status;

    public PolicyBreachOverride(
            String code,
            String title,
            String checksum,
            double rate,
            int bookingDate,
            double discount,
            double margin,
            String reviewer,
            int updatedAt,
            int expiresAt,
            PolicyBreachOverrideStatus status) {
        this.code = code;
        this.title = title;
        this.checksum = checksum;
        this.rate = rate;
        this.bookingDate = bookingDate;
        this.discount = discount;
        this.margin = margin;
        this.reviewer = reviewer;
        this.updatedAt = updatedAt;
        this.expiresAt = expiresAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getRate() {
        return rate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getDiscount() {
        return discount;
    }

    public double getMargin() {
        return margin;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public PolicyBreachOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(PolicyBreachOverrideStatus status) {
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

    public boolean canMoveTo(PolicyBreachOverrideStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(PolicyBreachOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("policy breach override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "policy breach override", code);
    }

    public double netValue() {
        return Math.round(((double) bookingDate + (double) updatedAt) * 100.0) / 100.0;
    }

    public PolicyBreachOverride copy() {
        return new PolicyBreachOverride(
                code,
                title,
                checksum,
                rate,
                bookingDate,
                discount,
                margin,
                reviewer,
                updatedAt,
                expiresAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
