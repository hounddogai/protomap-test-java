package com.acme.finance.taxops.taxreturn.metric;

import com.acme.finance.kit.text.Text;

/** The record of a tax return record and its current status. */
public final class TaxReturnRecord {
    private String code;
    private String label;
    private final String name;
    private final int retries;
    private String externalRef;
    private TaxReturnRecordStatus status;

    public TaxReturnRecord(
            String code,
            String label,
            String name,
            int retries,
            String externalRef,
            TaxReturnRecordStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.retries = retries;
        this.externalRef = externalRef;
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

    public String getName() {
        return name;
    }

    public int getRetries() {
        return retries;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public TaxReturnRecordStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnRecordStatus status) {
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

    public boolean canMoveTo(TaxReturnRecordStatus next) {
        switch (status) {
            case NEW -> {
                return next == TaxReturnRecordStatus.RUNNING || next == TaxReturnRecordStatus.DONE;
            }
            case QUEUED -> {
                return next == TaxReturnRecordStatus.DONE;
            }
            case RUNNING -> {
                return next == TaxReturnRecordStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "tax return record", code);
    }

    public double measuredValue() {
        return (double) retries;
    }

    public TaxReturnRecord copy() {
        return new TaxReturnRecord(code, label, name, retries, externalRef, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
