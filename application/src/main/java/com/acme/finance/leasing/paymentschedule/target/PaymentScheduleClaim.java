package com.acme.finance.leasing.paymentschedule.target;

import com.acme.finance.kit.text.Text;

/** One payment schedule claim, with what the planners need to act on it. */
public final class PaymentScheduleClaim {
    private String code;
    private String title;
    private final int bookingDate;
    private final double interestRate;
    private final int graceDays;
    private final double principal;
    private int version;
    private final double floorValue;
    private PaymentScheduleClaimStatus status;

    public PaymentScheduleClaim(
            String code,
            String title,
            int bookingDate,
            double interestRate,
            int graceDays,
            double principal,
            int version,
            double floorValue,
            PaymentScheduleClaimStatus status) {
        this.code = code;
        this.title = title;
        this.bookingDate = bookingDate;
        this.interestRate = interestRate;
        this.graceDays = graceDays;
        this.principal = principal;
        this.version = version;
        this.floorValue = floorValue;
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

    public int getBookingDate() {
        return bookingDate;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public PaymentScheduleClaimStatus getStatus() {
        return status;
    }

    public void setStatus(PaymentScheduleClaimStatus status) {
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

    public boolean canMoveTo(PaymentScheduleClaimStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == PaymentScheduleClaimStatus.COMPLETED || next == PaymentScheduleClaimStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == PaymentScheduleClaimStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(PaymentScheduleClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("payment schedule claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double netLoad() {
        return Math.round(((double) version + interestRate) * 100.0) / 100.0;
    }

    public PaymentScheduleClaim copy() {
        return new PaymentScheduleClaim(
                code,
                title,
                bookingDate,
                interestRate,
                graceDays,
                principal,
                version,
                floorValue,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
