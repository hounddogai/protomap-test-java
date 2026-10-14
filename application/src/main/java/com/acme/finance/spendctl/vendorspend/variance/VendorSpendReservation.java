package com.acme.finance.spendctl.vendorspend.variance;

import com.acme.finance.kit.text.Text;

/** A vendor spend reservation. Its code is unique within a tenant. */
public final class VendorSpendReservation {
    private String code;
    private String label;
    private String glAccount;
    private final int sequence;
    private final String name;
    private final int valueDate;
    private VendorSpendReservationStatus status;

    public VendorSpendReservation(
            String code,
            String label,
            String glAccount,
            int sequence,
            String name,
            int valueDate,
            VendorSpendReservationStatus status) {
        this.code = code;
        this.label = label;
        this.glAccount = glAccount;
        this.sequence = sequence;
        this.name = name;
        this.valueDate = valueDate;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public int getSequence() {
        return sequence;
    }

    public String getName() {
        return name;
    }

    public int getValueDate() {
        return valueDate;
    }

    public VendorSpendReservationStatus getStatus() {
        return status;
    }

    public void setStatus(VendorSpendReservationStatus status) {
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

    public boolean canMoveTo(VendorSpendReservationStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, FAILED -> {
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
                return next == VendorSpendReservationStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(VendorSpendReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("vendor spend reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedExposure() {
        return Math.round(((double) sequence + (double) valueDate) * 100.0) / 100.0;
    }

    public VendorSpendReservation copy() {
        return new VendorSpendReservation(code, label, glAccount, sequence, name, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
