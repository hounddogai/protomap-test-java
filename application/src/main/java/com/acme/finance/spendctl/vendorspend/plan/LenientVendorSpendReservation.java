package com.acme.finance.spendctl.vendorspend.plan;

import com.acme.finance.kit.text.Text;

/** A lenient vendor spend reservation. Its code is unique within a tenant. */
public final class LenientVendorSpendReservation {
    private String code;
    private String label;
    private final double rate;
    private final int attempts;
    private String glAccount;
    private int revision;
    private String checksum;
    private final double taxRate;
    private LenientVendorSpendReservationStatus status;

    public LenientVendorSpendReservation(
            String code,
            String label,
            double rate,
            int attempts,
            String glAccount,
            int revision,
            String checksum,
            double taxRate,
            LenientVendorSpendReservationStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.attempts = attempts;
        this.glAccount = glAccount;
        this.revision = revision;
        this.checksum = checksum;
        this.taxRate = taxRate;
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

    public double getRate() {
        return rate;
    }

    public int getAttempts() {
        return attempts;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public LenientVendorSpendReservationStatus getStatus() {
        return status;
    }

    public void setStatus(LenientVendorSpendReservationStatus status) {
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

    public boolean canMoveTo(LenientVendorSpendReservationStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == LenientVendorSpendReservationStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(LenientVendorSpendReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient vendor spend reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) attempts - rate) * 100.0) / 100.0;
    }

    public LenientVendorSpendReservation copy() {
        return new LenientVendorSpendReservation(
                code,
                label,
                rate,
                attempts,
                glAccount,
                revision,
                checksum,
                taxRate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
