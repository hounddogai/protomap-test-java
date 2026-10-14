package com.acme.finance.closeops.periodclose.closeestimate;

import com.acme.finance.kit.text.Text;

/** A weighted period close estimate. Its code is unique within a tenant. */
public final class WeightedPeriodCloseEstimate {
    private final String code;
    private String title;
    private final int durationMinutes;
    private double taxRate;
    private final int bookingDate;
    private String contactEmail;
    private int batchSize;
    private String ledgerCode;
    private final int quantity;
    private WeightedPeriodCloseEstimateStatus status;

    public WeightedPeriodCloseEstimate(
            String code,
            String title,
            int durationMinutes,
            double taxRate,
            int bookingDate,
            String contactEmail,
            int batchSize,
            String ledgerCode,
            int quantity,
            WeightedPeriodCloseEstimateStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.taxRate = taxRate;
        this.bookingDate = bookingDate;
        this.contactEmail = contactEmail;
        this.batchSize = batchSize;
        this.ledgerCode = ledgerCode;
        this.quantity = quantity;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public void setTaxRate(double taxRate) {
        this.taxRate = taxRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public int getQuantity() {
        return quantity;
    }

    public WeightedPeriodCloseEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedPeriodCloseEstimateStatus status) {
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

    public boolean canMoveTo(WeightedPeriodCloseEstimateStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(WeightedPeriodCloseEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted period close estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double effectiveLoad() {
        return Math.round((double) durationMinutes * (double) batchSize * 100.0) / 100.0;
    }

    public WeightedPeriodCloseEstimate copy() {
        return new WeightedPeriodCloseEstimate(
                code,
                title,
                durationMinutes,
                taxRate,
                bookingDate,
                contactEmail,
                batchSize,
                ledgerCode,
                quantity,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
