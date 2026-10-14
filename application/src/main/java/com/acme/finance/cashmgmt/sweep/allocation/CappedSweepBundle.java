package com.acme.finance.cashmgmt.sweep.allocation;

import com.acme.finance.kit.text.Text;

/** A capped sweep bundle. Its code is unique within a tenant. */
public final class CappedSweepBundle {
    private final String code;
    private final String label;
    private final double minimum;
    private final String channel;
    private final int bookingDate;
    private final int durationMinutes;
    private final String invoiceRef;
    private final double principal;
    private final String counterparty;
    private final String ledgerCode;
    private CappedSweepBundleStatus status;

    public CappedSweepBundle(
            String code,
            String label,
            double minimum,
            String channel,
            int bookingDate,
            int durationMinutes,
            String invoiceRef,
            double principal,
            String counterparty,
            String ledgerCode,
            CappedSweepBundleStatus status) {
        this.code = code;
        this.label = label;
        this.minimum = minimum;
        this.channel = channel;
        this.bookingDate = bookingDate;
        this.durationMinutes = durationMinutes;
        this.invoiceRef = invoiceRef;
        this.principal = principal;
        this.counterparty = counterparty;
        this.ledgerCode = ledgerCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getChannel() {
        return channel;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public CappedSweepBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CappedSweepBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedSweepBundleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == CappedSweepBundleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CappedSweepBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped sweep bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double adjustedValue() {
        return Math.round((principal - (double) durationMinutes) * 100.0) / 100.0;
    }

    public CappedSweepBundle copy() {
        return new CappedSweepBundle(
                code,
                label,
                minimum,
                channel,
                bookingDate,
                durationMinutes,
                invoiceRef,
                principal,
                counterparty,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
