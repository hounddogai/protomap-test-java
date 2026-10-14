package com.acme.finance.revrec.contract.review;

import com.acme.finance.kit.text.Text;

/** The record of a contract review and its current status. */
public final class ContractReview {
    private final String code;
    private final String name;
    private int updatedAt;
    private final double threshold;
    private int tenorDays;
    private final String unit;
    private final double discount;
    private final String ownerId;
    private final int bookingDate;
    private final String segment;
    private ContractReviewStatus status;

    public ContractReview(
            String code,
            String name,
            int updatedAt,
            double threshold,
            int tenorDays,
            String unit,
            double discount,
            String ownerId,
            int bookingDate,
            String segment,
            ContractReviewStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.threshold = threshold;
        this.tenorDays = tenorDays;
        this.unit = unit;
        this.discount = discount;
        this.ownerId = ownerId;
        this.bookingDate = bookingDate;
        this.segment = segment;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public String getUnit() {
        return unit;
    }

    public double getDiscount() {
        return discount;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getSegment() {
        return segment;
    }

    public ContractReviewStatus getStatus() {
        return status;
    }

    public void setStatus(ContractReviewStatus status) {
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

    public boolean canMoveTo(ContractReviewStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == ContractReviewStatus.GRANTED || next == ContractReviewStatus.REVOKED;
            }
            case GRANTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ContractReviewStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract review %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round(((double) bookingDate + (double) tenorDays) * 100.0) / 100.0;
    }

    public ContractReview copy() {
        return new ContractReview(
                code,
                name,
                updatedAt,
                threshold,
                tenorDays,
                unit,
                discount,
                ownerId,
                bookingDate,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
