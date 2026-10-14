package com.acme.finance.regreport.statutoryreturn.claim;

import com.acme.finance.kit.text.Text;

/** The record of a batched statutory return claim and its current status. */
public final class BatchedStatutoryReturnClaim {
    private final String code;
    private final String label;
    private String currency;
    private final int limit;
    private final double fxRate;
    private final int bookingDate;
    private String costCenter;
    private BatchedStatutoryReturnClaimStatus status;

    public BatchedStatutoryReturnClaim(
            String code,
            String label,
            String currency,
            int limit,
            double fxRate,
            int bookingDate,
            String costCenter,
            BatchedStatutoryReturnClaimStatus status) {
        this.code = code;
        this.label = label;
        this.currency = currency;
        this.limit = limit;
        this.fxRate = fxRate;
        this.bookingDate = bookingDate;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getLimit() {
        return limit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public BatchedStatutoryReturnClaimStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedStatutoryReturnClaimStatus status) {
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

    public boolean canMoveTo(BatchedStatutoryReturnClaimStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(BatchedStatutoryReturnClaimStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched statutory return claim %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "batched statutory return claim", code);
    }

    public double weightedExposure() {
        return Math.round(((double) bookingDate - fxRate) * 100.0) / 100.0;
    }

    public BatchedStatutoryReturnClaim copy() {
        return new BatchedStatutoryReturnClaim(code, label, currency, limit, fxRate, bookingDate, costCenter, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
