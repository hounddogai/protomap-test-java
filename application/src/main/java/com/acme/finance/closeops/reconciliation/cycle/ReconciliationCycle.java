package com.acme.finance.closeops.reconciliation.cycle;

import com.acme.finance.kit.text.Text;

/** A reconciliation cycle. Its code is unique within a tenant. */
public final class ReconciliationCycle {
    private final String code;
    private String title;
    private String invoiceRef;
    private String contactEmail;
    private final int sequence;
    private ReconciliationCycleStatus status;

    public ReconciliationCycle(
            String code,
            String title,
            String invoiceRef,
            String contactEmail,
            int sequence,
            ReconciliationCycleStatus status) {
        this.code = code;
        this.title = title;
        this.invoiceRef = invoiceRef;
        this.contactEmail = contactEmail;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public void setInvoiceRef(String invoiceRef) {
        this.invoiceRef = invoiceRef;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public int getSequence() {
        return sequence;
    }

    public ReconciliationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationCycleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ReconciliationCycleStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ReconciliationCycleStatus.SUSPENDED;
            }
            case PENDING -> {
                return next == ReconciliationCycleStatus.SUSPENDED || next == ReconciliationCycleStatus.CLOSED;
            }
            case ACTIVE -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                return next == ReconciliationCycleStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return (double) sequence;
    }

    public ReconciliationCycle copy() {
        return new ReconciliationCycle(code, title, invoiceRef, contactEmail, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
