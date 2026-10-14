package com.acme.finance.regreport.statutoryreturn.threshold;

import com.acme.finance.kit.text.Text;

/** A capped statutory return variance as the statutory return team keeps it. */
public final class CappedStatutoryReturnVariance {
    private final String code;
    private String label;
    private String externalRef;
    private final int bookingDate;
    private final double taxRate;
    private CappedStatutoryReturnVarianceStatus status;

    public CappedStatutoryReturnVariance(
            String code,
            String label,
            String externalRef,
            int bookingDate,
            double taxRate,
            CappedStatutoryReturnVarianceStatus status) {
        this.code = code;
        this.label = label;
        this.externalRef = externalRef;
        this.bookingDate = bookingDate;
        this.taxRate = taxRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public int getBookingDate() {
        return bookingDate;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public CappedStatutoryReturnVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(CappedStatutoryReturnVarianceStatus status) {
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

    public boolean canMoveTo(CappedStatutoryReturnVarianceStatus next) {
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
                return next == CappedStatutoryReturnVarianceStatus.REJECTED;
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

    public void moveTo(CappedStatutoryReturnVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped statutory return variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double effectiveExposure() {
        return Math.round(((double) bookingDate - taxRate) * 100.0) / 100.0;
    }

    public CappedStatutoryReturnVariance copy() {
        return new CappedStatutoryReturnVariance(code, label, externalRef, bookingDate, taxRate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
