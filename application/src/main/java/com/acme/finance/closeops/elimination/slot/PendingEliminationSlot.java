package com.acme.finance.closeops.elimination.slot;

import com.acme.finance.kit.text.Text;

/** A pending elimination slot as the elimination team keeps it. */
public final class PendingEliminationSlot {
    private String code;
    private String label;
    private final int priority;
    private final int sequence;
    private final String invoiceRef;
    private String segment;
    private double principal;
    private final double budget;
    private final String checksum;
    private PendingEliminationSlotStatus status;

    public PendingEliminationSlot(
            String code,
            String label,
            int priority,
            int sequence,
            String invoiceRef,
            String segment,
            double principal,
            double budget,
            String checksum,
            PendingEliminationSlotStatus status) {
        this.code = code;
        this.label = label;
        this.priority = priority;
        this.sequence = sequence;
        this.invoiceRef = invoiceRef;
        this.segment = segment;
        this.principal = principal;
        this.budget = budget;
        this.checksum = checksum;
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

    public int getPriority() {
        return priority;
    }

    public int getSequence() {
        return sequence;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public double getBudget() {
        return budget;
    }

    public String getChecksum() {
        return checksum;
    }

    public PendingEliminationSlotStatus getStatus() {
        return status;
    }

    public void setStatus(PendingEliminationSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(PendingEliminationSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == PendingEliminationSlotStatus.REVOKED || next == PendingEliminationSlotStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == PendingEliminationSlotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(PendingEliminationSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending elimination slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "pending elimination slot", code);
    }

    public double adjustedLoad() {
        return Math.round((principal + (double) priority) * 100.0) / 100.0;
    }

    public PendingEliminationSlot copy() {
        return new PendingEliminationSlot(
                code,
                label,
                priority,
                sequence,
                invoiceRef,
                segment,
                principal,
                budget,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
