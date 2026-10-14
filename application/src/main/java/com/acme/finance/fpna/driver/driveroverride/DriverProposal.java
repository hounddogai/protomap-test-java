package com.acme.finance.fpna.driver.driveroverride;

import com.acme.finance.kit.text.Text;

/** A driver proposal. Its code is unique within a tenant. */
public final class DriverProposal {
    private String code;
    private String label;
    private final double rate;
    private String notes;
    private final int graceDays;
    private DriverProposalStatus status;

    public DriverProposal(
            String code,
            String label,
            double rate,
            String notes,
            int graceDays,
            DriverProposalStatus status) {
        this.code = code;
        this.label = label;
        this.rate = rate;
        this.notes = notes;
        this.graceDays = graceDays;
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

    public String getNotes() {
        return notes;
    }

    public void setNotes(String notes) {
        this.notes = notes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public DriverProposalStatus getStatus() {
        return status;
    }

    public void setStatus(DriverProposalStatus status) {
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

    public boolean canMoveTo(DriverProposalStatus next) {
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
                return next == DriverProposalStatus.RETIRED;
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

    public void moveTo(DriverProposalStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("driver proposal %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double weightedValue() {
        return Math.round((rate + (double) graceDays) * 100.0) / 100.0;
    }

    public DriverProposal copy() {
        return new DriverProposal(code, label, rate, notes, graceDays, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
