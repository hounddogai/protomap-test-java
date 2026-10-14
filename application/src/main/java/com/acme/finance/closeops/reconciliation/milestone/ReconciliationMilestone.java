package com.acme.finance.closeops.reconciliation.milestone;

import com.acme.finance.kit.text.Text;

/** A reconciliation milestone as the reconciliation team keeps it. */
public final class ReconciliationMilestone {
    private String code;
    private final String label;
    private final int retries;
    private String category;
    private String source;
    private final int quantity;
    private ReconciliationMilestoneStatus status;

    public ReconciliationMilestone(
            String code,
            String label,
            int retries,
            String category,
            String source,
            int quantity,
            ReconciliationMilestoneStatus status) {
        this.code = code;
        this.label = label;
        this.retries = retries;
        this.category = category;
        this.source = source;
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

    public int getRetries() {
        return retries;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getSource() {
        return source;
    }

    public void setSource(String source) {
        this.source = source;
    }

    public int getQuantity() {
        return quantity;
    }

    public ReconciliationMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(ReconciliationMilestoneStatus status) {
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

    public boolean canMoveTo(ReconciliationMilestoneStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == ReconciliationMilestoneStatus.PENDING;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == ReconciliationMilestoneStatus.SUSPENDED || next == ReconciliationMilestoneStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ReconciliationMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("reconciliation milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedVolume() {
        return Math.round((double) quantity * (double) retries * 100.0) / 100.0;
    }

    public ReconciliationMilestone copy() {
        return new ReconciliationMilestone(code, label, retries, category, source, quantity, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
