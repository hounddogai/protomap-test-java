package com.acme.finance.revrec.contract.cycle;

import com.acme.finance.kit.text.Text;

/** A contract assignment as the contract team keeps it. */
public final class ContractAssignment {
    private final String code;
    private final String label;
    private final boolean archived;
    private final String source;
    private final String invoiceRef;
    private final double threshold;
    private final String name;
    private final String category;
    private ContractAssignmentStatus status;

    public ContractAssignment(
            String code,
            String label,
            boolean archived,
            String source,
            String invoiceRef,
            double threshold,
            String name,
            String category,
            ContractAssignmentStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.source = source;
        this.invoiceRef = invoiceRef;
        this.threshold = threshold;
        this.name = name;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getSource() {
        return source;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getName() {
        return name;
    }

    public String getCategory() {
        return category;
    }

    public ContractAssignmentStatus getStatus() {
        return status;
    }

    public void setStatus(ContractAssignmentStatus status) {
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

    public boolean canMoveTo(ContractAssignmentStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(ContractAssignmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("contract assignment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s [%s]", code, label);
    }

    public double measuredValue() {
        return threshold;
    }

    public ContractAssignment copy() {
        return new ContractAssignment(code, label, archived, source, invoiceRef, threshold, name, category, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
