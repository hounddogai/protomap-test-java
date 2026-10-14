package com.acme.finance.investor.commitment.cycle;

import com.acme.finance.kit.text.Text;

/** The record of a seasonal commitment cycle and its current status. */
public final class SeasonalCommitmentCycle {
    private String code;
    private String label;
    private String checksum;
    private final String invoiceRef;
    private final String timezone;
    private final int quantity;
    private SeasonalCommitmentCycleStatus status;

    public SeasonalCommitmentCycle(
            String code,
            String label,
            String checksum,
            String invoiceRef,
            String timezone,
            int quantity,
            SeasonalCommitmentCycleStatus status) {
        this.code = code;
        this.label = label;
        this.checksum = checksum;
        this.invoiceRef = invoiceRef;
        this.timezone = timezone;
        this.quantity = quantity;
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

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getQuantity() {
        return quantity;
    }

    public SeasonalCommitmentCycleStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalCommitmentCycleStatus status) {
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

    public boolean canMoveTo(SeasonalCommitmentCycleStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case DONE, FAILED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case DONE -> {
                return next == SeasonalCommitmentCycleStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalCommitmentCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal commitment cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "seasonal commitment cycle", code);
    }

    public double measuredValue() {
        return (double) quantity;
    }

    public SeasonalCommitmentCycle copy() {
        return new SeasonalCommitmentCycle(code, label, checksum, invoiceRef, timezone, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
