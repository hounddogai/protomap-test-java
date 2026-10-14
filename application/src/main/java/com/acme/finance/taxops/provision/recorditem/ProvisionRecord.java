package com.acme.finance.taxops.provision.recorditem;

import com.acme.finance.kit.text.Text;

/** A provision record. Its code is unique within a tenant. */
public final class ProvisionRecord {
    private final String code;
    private final String name;
    private final double discount;
    private final double ceiling;
    private final int retries;
    private ProvisionRecordStatus status;

    public ProvisionRecord(
            String code,
            String name,
            double discount,
            double ceiling,
            int retries,
            ProvisionRecordStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.ceiling = ceiling;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getRetries() {
        return retries;
    }

    public ProvisionRecordStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionRecordStatus status) {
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

    public boolean canMoveTo(ProvisionRecordStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ProvisionRecordStatus.DONE;
            }
            case RUNNING -> {
                return next == ProvisionRecordStatus.DONE || next == ProvisionRecordStatus.FAILED;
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

    public void moveTo(ProvisionRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double netLoad() {
        return Math.round((ceiling + (double) retries) * 100.0) / 100.0;
    }

    public ProvisionRecord copy() {
        return new ProvisionRecord(code, name, discount, ceiling, retries, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
