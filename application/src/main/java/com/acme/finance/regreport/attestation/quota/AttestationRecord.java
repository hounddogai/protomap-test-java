package com.acme.finance.regreport.attestation.quota;

import com.acme.finance.kit.text.Text;

/** A attestation record as the attestation team keeps it. */
public final class AttestationRecord {
    private String code;
    private String name;
    private int updatedAt;
    private final double taxRate;
    private String invoiceRef;
    private AttestationRecordStatus status;

    public AttestationRecord(
            String code,
            String name,
            int updatedAt,
            double taxRate,
            String invoiceRef,
            AttestationRecordStatus status) {
        this.code = code;
        this.name = name;
        this.updatedAt = updatedAt;
        this.taxRate = taxRate;
        this.invoiceRef = invoiceRef;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public AttestationRecordStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationRecordStatus status) {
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

    public boolean canMoveTo(AttestationRecordStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == AttestationRecordStatus.WITHDRAWN;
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
                return next == AttestationRecordStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AttestationRecordStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation record %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "attestation record", code);
    }

    public double adjustedVolume() {
        return Math.round(((double) updatedAt + taxRate) * 100.0) / 100.0;
    }

    public AttestationRecord copy() {
        return new AttestationRecord(code, name, updatedAt, taxRate, invoiceRef, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
