package com.acme.finance.credit.limitbreach.bundle;

import com.acme.finance.kit.text.Text;

/** One fallback limit breach checkpoint, with what the planners need to act on it. */
public final class FallbackLimitBreachCheckpoint {
    private final String code;
    private final String name;
    private int expiresAt;
    private final int bookingDate;
    private final String notes;
    private final String invoiceRef;
    private final int startsAt;
    private final String ledgerCode;
    private final double approvalLimit;
    private final double fxRate;
    private final int retries;
    private FallbackLimitBreachCheckpointStatus status;

    public FallbackLimitBreachCheckpoint(
            String code,
            String name,
            int expiresAt,
            int bookingDate,
            String notes,
            String invoiceRef,
            int startsAt,
            String ledgerCode,
            double approvalLimit,
            double fxRate,
            int retries,
            FallbackLimitBreachCheckpointStatus status) {
        this.code = code;
        this.name = name;
        this.expiresAt = expiresAt;
        this.bookingDate = bookingDate;
        this.notes = notes;
        this.invoiceRef = invoiceRef;
        this.startsAt = startsAt;
        this.ledgerCode = ledgerCode;
        this.approvalLimit = approvalLimit;
        this.fxRate = fxRate;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public String getNotes() {
        return notes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getFxRate() {
        return fxRate;
    }

    public int getRetries() {
        return retries;
    }

    public FallbackLimitBreachCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackLimitBreachCheckpointStatus status) {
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

    public boolean canMoveTo(FallbackLimitBreachCheckpointStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == FallbackLimitBreachCheckpointStatus.REVOKED;
            }
            case GRANTED -> {
                return next == FallbackLimitBreachCheckpointStatus.REVOKED;
            }
            case REVOKED -> {
                return next == FallbackLimitBreachCheckpointStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(FallbackLimitBreachCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback limit breach checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedVolume() {
        return Math.round(((double) retries - (double) expiresAt) * 100.0) / 100.0;
    }

    public FallbackLimitBreachCheckpoint copy() {
        return new FallbackLimitBreachCheckpoint(
                code,
                name,
                expiresAt,
                bookingDate,
                notes,
                invoiceRef,
                startsAt,
                ledgerCode,
                approvalLimit,
                fxRate,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
