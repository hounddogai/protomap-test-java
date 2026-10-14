package com.acme.finance.taxops.withholding.checkpoint;

import com.acme.finance.kit.text.Text;

/** A withholding schedule. Its code is unique within a tenant. */
public final class WithholdingSchedule {
    private String code;
    private String label;
    private final String country;
    private final double threshold;
    private int updatedAt;
    private int bookingDate;
    private String checksum;
    private final String counterparty;
    private final double amount;
    private final String glAccount;
    private WithholdingScheduleStatus status;

    public WithholdingSchedule(
            String code,
            String label,
            String country,
            double threshold,
            int updatedAt,
            int bookingDate,
            String checksum,
            String counterparty,
            double amount,
            String glAccount,
            WithholdingScheduleStatus status) {
        this.code = code;
        this.label = label;
        this.country = country;
        this.threshold = threshold;
        this.updatedAt = updatedAt;
        this.bookingDate = bookingDate;
        this.checksum = checksum;
        this.counterparty = counterparty;
        this.amount = amount;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getCountry() {
        return country;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public void setBookingDate(int bookingDate) {
        this.bookingDate = bookingDate;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public double getAmount() {
        return amount;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public WithholdingScheduleStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingScheduleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WithholdingScheduleStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WithholdingScheduleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding schedule %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double effectiveExposure() {
        return Math.round((double) bookingDate * (double) updatedAt * 100.0) / 100.0;
    }

    public WithholdingSchedule copy() {
        return new WithholdingSchedule(
                code,
                label,
                country,
                threshold,
                updatedAt,
                bookingDate,
                checksum,
                counterparty,
                amount,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
